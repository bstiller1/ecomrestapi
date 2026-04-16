package org.example.ecomrestapi.repository;

import org.example.ecomrestapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>{
    // Interface to the methods: save(), findAll(), findById(), etc.
}
