package com.ecom.service;

import com.ecom.model.Product;
import com.ecom.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ProductService {

    private final ProductRepository repository;
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public void save(Product product) {
        repository.save(product);
    }

    public Product findById(Long id) {
        return repository.findById(id);
    }

    public void updateStock(Long productId, int newQuantity) {
        repository.updateStock(productId, newQuantity);
    }

    public Map<String, Integer> countProductsByVendor() {
        return repository.countProductsByVendor();
    }
}