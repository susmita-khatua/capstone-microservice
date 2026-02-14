package com.capstone.aggregationservice.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class InventoryResponse {
    private String id;
    private String productId;
    private int quantity;
}
