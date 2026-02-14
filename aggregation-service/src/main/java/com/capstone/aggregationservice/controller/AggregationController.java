package com.capstone.aggregationservice.controller;

import com.capstone.aggregationservice.dto.AggregatedOrderDetails;
import com.capstone.aggregationservice.service.AggregationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/aggregate")
@RequiredArgsConstructor
public class AggregationController {

    private final AggregationService service;

    @GetMapping("/order/{orderId}")
    public ResponseEntity<AggregatedOrderDetails> getOrderDetails(@PathVariable String orderId) {
        return ResponseEntity.ok(service.getFullOrderDetails(orderId));
    }
}
