package com.example.springmvclab.model;

public class Product {

    private Long id;
    private String name;
    private String category;
    private Double price;
    private Integer stock;
    private String image;

    public Product(Long id, String name, String category,
                   Double price, Integer stock, String image) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
        this.image = image;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public Double getPrice() { return price; }
    public Integer getStock() { return stock; }
    public String getImage() { return image; }
}