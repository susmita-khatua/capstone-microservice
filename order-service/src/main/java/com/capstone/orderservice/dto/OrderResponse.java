package com.capstone.orderservice.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponse {
    private String orderId;
    private Double amount;
    private String status;
    private List<OrderItemResponse> items;
}
