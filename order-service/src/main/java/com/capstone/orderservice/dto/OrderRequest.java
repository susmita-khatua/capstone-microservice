package com.capstone.orderservice.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRequest {

    @NotEmpty(message = "User email is required")
    private String userEmail;

    @NotNull(message = "Items cannot be null")
    private List<OrderItemRequest> items;
}
