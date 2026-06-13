package com.example.inventorybe.service;

import com.example.inventorybe.entity.Product;
import com.example.inventorybe.exception.ProductNotFoundException;
import com.example.inventorybe.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getById (Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("sản phẩm không tồn tại"));
    }
}

