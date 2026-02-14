package com.capstone.notificationservice.service;

import com.capstone.notificationservice.dto.NotificationRequest;
import com.capstone.notificationservice.dto.NotificationResponse;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    public NotificationResponse sendOrderNotification(NotificationRequest request) {

        // mock sending email
        System.out.println("📧 Sending notification to " + request.getEmail());

        return NotificationResponse.builder()
                .orderId(request.getOrderId())
                .status("SENT")
                .info("Notification sent successfully")
                .build();
    }
}
