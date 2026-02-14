package com.capstone.productservice.service;

import com.capstone.productservice.dto.ProductRequest;
import com.capstone.productservice.dto.ProductResponse;

import java.util.List;

public interface ProductService {

    ProductResponse createProduct(ProductRequest request);

    ProductResponse updateProduct(String productId, ProductRequest request);

    ProductResponse getProduct(String productId);

    List<ProductResponse> getAllProducts();

    void deleteProduct(String productId);
}
