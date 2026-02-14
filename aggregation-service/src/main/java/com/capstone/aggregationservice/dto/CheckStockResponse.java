package com.capstone.aggregationservice.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class CheckStockResponse {
    private String productId;
    private boolean inStock;
    private int availableQuantity;
}
