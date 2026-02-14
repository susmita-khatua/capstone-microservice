package com.capstone.paymentservice.service;

import com.capstone.paymentservice.dto.PaymentRequest;
import com.capstone.paymentservice.dto.PaymentResponse;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class PaymentService {

    public PaymentResponse processPayment(PaymentRequest request) {

        // 90% success rate
        boolean success = ThreadLocalRandom.current().nextInt(100) < 90;

        String transactionId = "TXN-" + UUID.randomUUID();

        return PaymentResponse.builder()
                .success(success)
                .transactionId(transactionId)
                .message(success ? "Payment successful" : "Payment failed")
                .build();
    }
}
