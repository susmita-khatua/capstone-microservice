package com.capstone.orderservice.mapper;

import com.capstone.orderservice.dto.*;
import com.capstone.orderservice.entity.Order;
import com.capstone.orderservice.entity.OrderItem;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "items", ignore = true)
    @Mapping(target = "status", ignore = true)
    Order toOrder(OrderRequest request);

    OrderItem toOrderItem(OrderItemRequest request);

    OrderResponse toOrderResponse(Order order);

    OrderItemResponse toOrderItemResponse(OrderItem item);
}
