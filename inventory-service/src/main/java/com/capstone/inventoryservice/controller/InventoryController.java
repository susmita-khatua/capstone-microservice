package com.capstone.inventoryservice.controller;

import com.capstone.inventoryservice.dto.*;
import com.capstone.inventoryservice.service.InventoryService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService service;

    @PostMapping
    public ResponseEntity<InventoryResponse> add(@Valid @RequestBody InventoryRequest request) {
        return ResponseEntity.ok(service.addInventory(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InventoryResponse> update(
            @PathVariable String id,
            @Valid @RequestBody InventoryRequest request) {
        return ResponseEntity.ok(service.updateInventory(id, request));
    }

    @GetMapping
    public ResponseEntity<List<InventoryResponse>> all() {
        return ResponseEntity.ok(service.getAllInventory());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InventoryResponse> get(@PathVariable String id) {
        return ResponseEntity.ok(service.getInventory(id));
    }

    @GetMapping("/check/{productId}")
    public ResponseEntity<CheckStockResponse> check(@PathVariable String productId) {
        return ResponseEntity.ok(service.checkStock(productId));
    }
}
