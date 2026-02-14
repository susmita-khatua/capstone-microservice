package com.capstone.aggregationservice.client;

import com.capstone.aggregationservice.dto.OrderResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "order-service")
public interface OrderClient {

    @GetMapping("/orders/{id}")
    OrderResponse getOrder(@PathVariable String id);
}
