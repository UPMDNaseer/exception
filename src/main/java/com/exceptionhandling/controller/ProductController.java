package com.exceptionhandling.controller;

import com.exceptionhandling.entity.ErrorResponse;
import com.exceptionhandling.entity.Product;
import com.exceptionhandling.exception.ProductNotFoundException;
import com.exceptionhandling.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProduct(@PathVariable Long id) {

        try {
            Product product = service.getProductById(id).orElseThrow(() -> new ProductNotFoundException("product is not found: " + id));
            return ResponseEntity.ok(product);
        }catch (ProductNotFoundException e){
            ErrorResponse productNotFound = new ErrorResponse(LocalDateTime.now(), e.getMessage(), "product not found");
            return new ResponseEntity<>(productNotFound, HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return service.createProduct(product);
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
        return service.updateProduct(id, product);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
    }
}
