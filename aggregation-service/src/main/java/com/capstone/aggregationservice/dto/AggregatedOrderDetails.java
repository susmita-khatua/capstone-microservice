package com.capstone.aggregationservice.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class AggregatedOrderDetails {

    private OrderResponse order;
    private ProductResponse product;
    private InventoryResponse inventory;
    private PaymentResponse payment;
}
