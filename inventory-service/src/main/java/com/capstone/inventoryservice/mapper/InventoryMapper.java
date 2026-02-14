package com.capstone.inventoryservice.mapper;

import com.capstone.inventoryservice.dto.InventoryRequest;
import com.capstone.inventoryservice.dto.InventoryResponse;
import com.capstone.inventoryservice.entity.Inventory;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface InventoryMapper {

    @Mapping(target = "id", ignore = true)
    Inventory toInventory(InventoryRequest request);

    InventoryResponse toResponse(Inventory inventory);
}
