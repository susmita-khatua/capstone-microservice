package com.capstone.aggregationservice.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class OrderResponse {

    private String id;
    private double totalAmount;
    private String orderStatus;
}
