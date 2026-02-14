package com.capstone.productservice.repository;

import com.capstone.productservice.entity.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void testSaveProduct() {
        Product p = new Product(null, "Mobile", "Samsung", 20000.0, 5);
        Product saved = productRepository.save(p);

        assertNotNull(saved.getId());
        assertEquals("Mobile", saved.getName());
    }
}
