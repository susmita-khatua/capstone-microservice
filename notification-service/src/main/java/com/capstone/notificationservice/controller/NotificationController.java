package com.capstone.notificationservice.controller;

import com.capstone.notificationservice.dto.NotificationRequest;
import com.capstone.notificationservice.dto.NotificationResponse;
import com.capstone.notificationservice.service.NotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping("/order")
    public ResponseEntity<NotificationResponse> sendOrderNotification(
            @Valid @RequestBody NotificationRequest request) {

        return ResponseEntity.ok(notificationService.sendOrderNotification(request));
    }
}
