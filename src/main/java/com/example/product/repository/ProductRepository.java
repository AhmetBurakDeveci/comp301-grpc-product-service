package com.example.product.repository;

import com.example.product.Product;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ProductRepository {
    private final List<Product> products = new ArrayList<>();

    public ProductRepository() {
        products.add(Product.newBuilder()
                .setProductId(101)
                .setName("Wireless Noise-Cancelling Headphones")
                .setDescription("Over-ear Bluetooth headphones with active noise cancellation")
                .setPrice(249.99)
                .setAvailable(true)
                .setCategory("Electronics")
                .setRating(4.8f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(102)
                .setName("Mechanical Gaming Keyboard")
                .setDescription("RGB backlit mechanical keyboard with tactile switches")
                .setPrice(119.50)
                .setAvailable(false)
                .setCategory("Electronics")
                .setRating(4.6f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(103)
                .setName("Designing Data-Intensive Applications")
                .setDescription("The big ideas behind reliable, scalable, and maintainable systems")
                .setPrice(45.00)
                .setAvailable(true)
                .setCategory("Books")
                .setRating(4.9f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(104)
                .setName("Clean Architecture")
                .setDescription("A Craftsman's Guide to Software Structure and Design")
                .setPrice(38.90)
                .setAvailable(true)
                .setCategory("Books")
                .setRating(4.7f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(105)
                .setName("Smart LED Desk Lamp")
                .setDescription("Adjustable color temperature lamp with wireless charging base")
                .setPrice(59.99)
                .setAvailable(true)
                .setCategory("Home")
                .setRating(4.4f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(106)
                .setName("Ceramic Pour-Over Coffee Set")
                .setDescription("Handcrafted ceramic dripper and server for specialty coffee")
                .setPrice(34.50)
                .setAvailable(false)
                .setCategory("Home")
                .setRating(4.5f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(107)
                .setName("USB-C Multiport Hub")
                .setDescription("7-in-1 aluminum adapter with HDMI, USB 3.0, and SD card reader")
                .setPrice(42.00)
                .setAvailable(true)
                .setCategory("Accessories")
                .setRating(4.3f)
                .build());
    }

    public Optional<Product> findById(int productId) {
        return products.stream()
                .filter(p -> p.getProductId() == productId)
                .findFirst();
    }

    public List<Product> findAll() {
        return new ArrayList<>(products);
    }

    public List<Product> findAvailable() {
        return products.stream()
                .filter(Product::getAvailable)
                .collect(Collectors.toList());
    }
}