package com.capstone.orderservice.service;

import com.capstone.orderservice.client.InventoryClient;
import com.capstone.orderservice.client.NotificationClient;
import com.capstone.orderservice.client.PaymentClient;
import com.capstone.orderservice.dto.*;
import com.capstone.orderservice.entity.Order;
import com.capstone.orderservice.entity.OrderStatus;
import com.capstone.orderservice.exception.OrderNotFoundException;
import com.capstone.orderservice.mapper.OrderMapper;
import com.capstone.orderservice.repository.OrderRepository;
import com.capstone.orderservice.service.OrderService;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final PaymentClient paymentClient;
    private final NotificationClient notificationClient;
    private final InventoryClient inventoryClient;
    private final OrderMapper orderMapper;

    @Override
    @Transactional
    public OrderResponse placeOrder(OrderRequest request) {

        Order order = orderMapper.toOrder(request);
        order.setStatus(OrderStatus.PENDING);

        double total = request.getItems().stream()
                .mapToDouble(i -> i.getQuantity() * i.getPrice())
                .sum();

        order.setTotalAmount(total);

        // Save initial order
        order = orderRepository.save(order);

        inventoryClient.checkInventory(new InventoryCheckRequest(request.getItems()));

        PaymentResponse paymentResponse =
                paymentClient.processPayment(new PaymentRequest(order.getId(), total));

        if (!paymentResponse.isSuccess()) {
            order.setStatus(OrderStatus.PAYMENT_FAILED);
            orderRepository.save(order);
            throw new RuntimeException("Payment failed");
        }

        order.setStatus(OrderStatus.CONFIRMED);
        orderRepository.save(order);

        notificationClient.sendOrderNotification(
                new NotificationRequest(order.getId(), order.getUserEmail(), "Order placed")
        );

        return orderMapper.toOrderResponse(order);
    }

    @Override
    public OrderResponse getOrderById(String orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new OrderNotFoundException("Order not found: " + orderId));

        return orderMapper.toOrderResponse(order);
    }
}
