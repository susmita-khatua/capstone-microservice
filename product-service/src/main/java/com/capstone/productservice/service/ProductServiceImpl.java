package com.capstone.productservice.service;

import com.capstone.productservice.dto.ProductRequest;
import com.capstone.productservice.dto.ProductResponse;
import com.capstone.productservice.entity.Product;
import com.capstone.productservice.exception.ProductNotFoundException;
import com.capstone.productservice.mapper.ProductMapper;
import com.capstone.productservice.repository.ProductRepository;
import com.capstone.productservice.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper mapper;

    @Override
    public ProductResponse createProduct(ProductRequest request) {
        Product product = mapper.toProduct(request);
        return mapper.toProductResponse(productRepository.save(product));
    }

    @Override
    public ProductResponse updateProduct(String productId, ProductRequest request) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());

        return mapper.toProductResponse(productRepository.save(product));
    }

    @Override
    public ProductResponse getProduct(String productId) {
        return productRepository.findById(productId)
                .map(mapper::toProductResponse)
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));
    }

    @Override
    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(mapper::toProductResponse)
                .toList();
    }

    @Override
    public void deleteProduct(String productId) {
        if (!productRepository.existsById(productId))
            throw new ProductNotFoundException("Product not found");
        productRepository.deleteById(productId);
    }
}
