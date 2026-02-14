package com.capstone.orderservice.dto;

import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryCheckRequest {
    private List<OrderItemRequest> items;
}
