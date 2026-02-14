package com.capstone.orderservice.client;

import com.capstone.orderservice.dto.InventoryCheckRequest;
import com.capstone.orderservice.dto.InventoryCheckResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "inventory-service")
public interface InventoryClient {
    @PostMapping("/inventory/check")
    InventoryCheckResponse checkInventory(@RequestBody InventoryCheckRequest request);
}
