package com.capstone.inventoryservice.service;

import com.capstone.inventoryservice.dto.*;

import java.util.List;

public interface InventoryService {

    InventoryResponse addInventory(InventoryRequest request);

    InventoryResponse updateInventory(String id, InventoryRequest request);

    List<InventoryResponse> getAllInventory();

    InventoryResponse getInventory(String id);

    CheckStockResponse checkStock(String productId);

    void reduceStock(String productId, Integer quantity);
}
