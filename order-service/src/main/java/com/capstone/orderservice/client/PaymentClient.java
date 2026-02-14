package com.capstone.orderservice.client;

import com.capstone.orderservice.dto.PaymentRequest;
import com.capstone.orderservice.dto.PaymentResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "payment-service")
public interface PaymentClient {
    @PostMapping("/payment")
    PaymentResponse processPayment(@RequestBody PaymentRequest request);
}
