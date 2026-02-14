package com.capstone.aggregationservice.service;

import com.capstone.aggregationservice.client.*;
import com.capstone.aggregationservice.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AggregationServiceImpl implements AggregationService {

    private final OrderClient orderClient;
    private final ProductClient productClient;
    private final InventoryClient inventoryClient;
    private final PaymentClient paymentClient;

    @Override
    public AggregatedOrderDetails getFullOrderDetails(String orderId) {

        OrderResponse order = orderClient.getOrder(orderId);

        ProductResponse product = productClient.getProduct(order.getId());

        InventoryResponse inventory = inventoryClient.getInventoryByProduct(product.getId());

        PaymentResponse payment = paymentClient.getPaymentByOrderId(orderId);

        return AggregatedOrderDetails.builder()
                .order(order)
                .product(product)
                .inventory(inventory)
                .payment(payment)
                .build();
    }
}
