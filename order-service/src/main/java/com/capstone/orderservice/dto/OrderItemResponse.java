package com.capstone.orderservice.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OrderItemResponse {
    private String sku;
    private Integer quantity;
    private Double price;
}
