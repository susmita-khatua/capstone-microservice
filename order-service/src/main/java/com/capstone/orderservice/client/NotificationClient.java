package com.capstone.orderservice.client;

import com.capstone.orderservice.dto.NotificationRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "notification-service")
public interface NotificationClient {
    @PostMapping("/notifications/order")
    void sendOrderNotification(@RequestBody NotificationRequest request);
}
