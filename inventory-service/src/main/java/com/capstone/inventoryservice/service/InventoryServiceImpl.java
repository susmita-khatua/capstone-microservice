package com.capstone.inventoryservice.service;

import com.capstone.inventoryservice.dto.*;
import com.capstone.inventoryservice.entity.Inventory;
import com.capstone.inventoryservice.exception.InventoryNotFoundException;
import com.capstone.inventoryservice.mapper.InventoryMapper;
import com.capstone.inventoryservice.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository repository;
    private final InventoryMapper mapper;

    @Override
    public InventoryResponse addInventory(InventoryRequest request) {
        Inventory inv = mapper.toInventory(request);
        return mapper.toResponse(repository.save(inv));
    }

    @Override
    public InventoryResponse updateInventory(String id, InventoryRequest request) {
        Inventory inv = repository.findById(id)
                .orElseThrow(() -> new InventoryNotFoundException("Inventory not found"));

        inv.setProductId(request.getProductId());
        inv.setQuantity(request.getQuantity());

        return mapper.toResponse(repository.save(inv));
    }

    @Override
    public List<InventoryResponse> getAllInventory() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public InventoryResponse getInventory(String id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new InventoryNotFoundException("Inventory not found"));
    }

    @Override
    public CheckStockResponse checkStock(String productId) {
        Inventory inv = repository.findByProductId(productId)
                .orElseThrow(() -> new InventoryNotFoundException("Product not found in inventory"));

        return CheckStockResponse.builder()
                .productId(productId)
                .inStock(inv.getQuantity() > 0)
                .availableQuantity(inv.getQuantity())
                .build();
    }

    @Override
    public void reduceStock(String productId, Integer quantity) {
        Inventory inv = repository.findByProductId(productId)
                .orElseThrow(() -> new InventoryNotFoundException("Product not found in inventory"));

        if (inv.getQuantity() < quantity)
            throw new RuntimeException("Insufficient stock");

        inv.setQuantity(inv.getQuantity() - quantity);
        repository.save(inv);
    }
}
