package com.capstone.orderservice.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemRequest {

    private String productId;
    private Integer quantity;
    private Double price;
}
