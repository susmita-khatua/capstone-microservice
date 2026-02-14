package com.capstone.orderservice.service;

import com.capstone.orderservice.dto.OrderRequest;
import com.capstone.orderservice.dto.OrderResponse;

public interface OrderService {
        OrderResponse placeOrder(OrderRequest request);
        OrderResponse getOrderById(String orderId);
    }
    
