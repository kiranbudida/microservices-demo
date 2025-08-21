package com.example.product_service.service;

import com.example.product_service.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductService {
    Page<Product> getAll(Pageable pageable);
    Product getById(Long Id);
    Product create(Product product);
}
