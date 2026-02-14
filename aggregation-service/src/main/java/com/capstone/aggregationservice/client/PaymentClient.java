package com.capstone.aggregationservice.client;

import com.capstone.aggregationservice.dto.PaymentResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "payment-service")
public interface PaymentClient {

    @GetMapping("/payment/{orderId}")
    PaymentResponse getPaymentByOrderId(@PathVariable String orderId);
}
