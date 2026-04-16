package org.example.ecomrestapi.model;

import jakarta.persistence.*;

@Entity // Tells JPA that this class should be mapped to a DB table
@Table(name = "products")
public class Product {
    @Id // makes this primary key in the table
    @GeneratedValue(strategy = GenerationType.IDENTITY) // increment by one
    private Long id;
    @Column(nullable = false) // not null
    private String name;
    private Double price;
    private Integer stockCount;

    @Column(columnDefinition = "TEXT")
    private String description;

    public Product() {
    }

    public Product(Long id, String name, Double price, Integer stockCount, String description) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stockCount = stockCount;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getStockCount() {
        return stockCount;
    }

    public void setStockCount(Integer stockCount) {
        this.stockCount = stockCount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
