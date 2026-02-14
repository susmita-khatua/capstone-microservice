package com.capstone.aggregationservice.client;

import com.capstone.aggregationservice.dto.InventoryResponse;
import com.capstone.aggregationservice.dto.CheckStockResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "inventory-service")
public interface InventoryClient {

    @GetMapping("/inventory/{productId}")
    InventoryResponse getInventoryByProduct(@PathVariable String productId);

    @GetMapping("/inventory/check/{productId}")
    CheckStockResponse checkStock(@PathVariable String productId);
}
