package com.capstone.aggregationservice.service;

import com.capstone.aggregationservice.dto.AggregatedOrderDetails;

public interface AggregationService {

    AggregatedOrderDetails getFullOrderDetails(String orderId);
}
