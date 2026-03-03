package com.example.springmvclab.service;

import com.example.springmvclab.model.Product;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final List<Product> products = List.of(
            new Product(1L, "Laptop ASUS", "Elektronik", 12500000.0, 15, "/images/laptop.jpg"),
            new Product(2L, "Mouse Logitech", "Elektronik", 350000.0, 50, "/images/mouse.jpg"),
            new Product(3L, "Buku Java Programming", "Buku", 150000.0, 30, "/images/java.jpg"),
            new Product(4L, "Kopi Arabica 250g", "Makanan", 85000.0, 100, "/images/kopi.jpg"),
            new Product(5L, "Headphone Sony", "Elektronik", 1200000.0, 20, "/images/headphone.jpg"),
            new Product(6L, "Novel Laskar Pelangi", "Buku", 75000.0, 45, "/images/laskar.jpg")
    );

    // ================= BASIC =================

    public List<Product> findAll() {
        return products;
    }

    public Optional<Product> findById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    public List<Product> findByCategory(String category) {
        return products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    public List<Product> search(String keyword) {
        return products.stream()
                .filter(p -> p.getName().toLowerCase()
                        .contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<String> getAllCategories() {
        return products.stream()
                .map(Product::getCategory)
                .distinct()
                .collect(Collectors.toList());
    }

    // ================= STATISTICS =================

    public Map<String, Long> getTotalPerCategory() {
        return products.stream()
                .collect(Collectors.groupingBy(
                        Product::getCategory,
                        Collectors.counting()
                ));
    }

    public Product getMostExpensive() {
        return products.stream()
                .max(Comparator.comparing(Product::getPrice))
                .orElse(null);
    }

    public Product getCheapest() {
        return products.stream()
                .min(Comparator.comparing(Product::getPrice))
                .orElse(null);
    }

    public Double getAveragePrice() {
        return products.stream()
                .mapToDouble(Product::getPrice)
                .average()
                .orElse(0.0);
    }

    public Long getLowStockCount() {
        return products.stream()
                .filter(p -> p.getStock() < 20)
                .count();
    }
}