package com.exceptionhandling.service;

import com.exceptionhandling.entity.Product;
import com.exceptionhandling.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return repo.findById(id);
    }

    public Product createProduct(Product product) {
        return repo.save(product);
    }

    public Product updateProduct(Long id, Product newProduct) {
        Product existing = repo.findById(id).orElse(null);  // no exception handling
        if (existing != null) {
            existing.setName(newProduct.getName());
            existing.setDescription(newProduct.getDescription());
            existing.setPrice(newProduct.getPrice());
            return repo.save(existing);
        }
        return null;
    }

    public void deleteProduct(Long id) {
        repo.deleteById(id);
    }
}
