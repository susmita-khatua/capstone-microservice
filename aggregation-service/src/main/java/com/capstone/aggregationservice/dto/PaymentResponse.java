package com.capstone.aggregationservice.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class PaymentResponse {

    private String id;
    private String orderId;
    private String paymentStatus;
    private String transactionId;
}
