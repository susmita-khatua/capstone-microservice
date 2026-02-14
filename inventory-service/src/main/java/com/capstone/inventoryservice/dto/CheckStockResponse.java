package com.capstone.inventoryservice.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CheckStockResponse {

    private String productId;
    private boolean inStock;
    private Integer availableQuantity;
}
