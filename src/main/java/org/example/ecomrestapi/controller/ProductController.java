package org.example.ecomrestapi.controller;

import org.example.ecomrestapi.model.Product;
import org.example.ecomrestapi.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController // Marks this class as a REST API Controller
@RequestMapping("/api/products") // Base URL for all routes
public class ProductController {
    @Autowired // DI: Spring automatically provides the Repository Instance
    private ProductRepository productRepository;

    /**
     * GET /api/products
     * Fetches all products from the DB
     */
    @GetMapping
    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }
    /**
     * POST /api/products
     * Accepts a JSON body and save a new products
     */
    @PostMapping
    public Product createProduct(@RequestBody Product product){
        return productRepository.save(product);
    }
    /**
     * GET /api/products{id}
     * Fetch product by id
     */
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id){
        return productRepository.findById(id)
                .map(product -> ResponseEntity.ok().body(product))
                .orElse(ResponseEntity.notFound().build());
    }
}
