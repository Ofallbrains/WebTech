package com.example.question4_ecommerce_api.controller;

import com.example.question4_ecommerce_api.model.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private List<Product> products = new ArrayList<>();

    public ProductController() {

        products.add(new Product(1L,"iPhone 14","Apple smartphone",
                999.0,"Electronics",5,"Apple"));

        products.add(new Product(2L,"Galaxy S23","Samsung smartphone",
                899.0,"Electronics",10,"Samsung"));

        products.add(new Product(3L,"HP Laptop","15 inch laptop",
                1200.0,"Computers",3,"HP"));

        products.add(new Product(4L,"Dell Laptop","Gaming laptop",
                1500.0,"Computers",0,"Dell"));

        products.add(new Product(5L,"Nike Shoes","Running shoes",
                120.0,"Footwear",25,"Nike"));

        products.add(new Product(6L,"Adidas Sneakers","Casual sneakers",
                100.0,"Footwear",20,"Adidas"));

        products.add(new Product(7L,"Office Chair","Ergonomic chair",
                200.0,"Furniture",7,"Ikea"));

        products.add(new Product(8L,"Dining Table","Wooden table",
                500.0,"Furniture",2,"Ikea"));

        products.add(new Product(9L,"Bluetooth Headphones","Noise cancelling",
                250.0,"Accessories",15,"Sony"));

        products.add(new Product(10L,"Smart Watch","Fitness tracker",
                300.0,"Accessories",8,"Apple"));
    }

    // GET ALL
    @GetMapping
    public List<Product> getAllProducts(
            @RequestParam(defaultValue="0") int page,
            @RequestParam(defaultValue="5") int limit) {

        int start = page * limit;
        int end = Math.min(start + limit, products.size());

        return products.subList(start, end);
    }

    // GET BY ID
    @GetMapping("/{productId}")
    public ResponseEntity<Product> getProductById(@PathVariable Long productId) {

        return products.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst()
                .map(p -> ResponseEntity.ok(p))
                .orElse(ResponseEntity.notFound().build());
    }

    // BY CATEGORY
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category) {

        return products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    // BY BRAND
    @GetMapping("/brand/{brand}")
    public List<Product> getByBrand(@PathVariable String brand) {

        return products.stream()
                .filter(p -> p.getBrand().equalsIgnoreCase(brand))
                .collect(Collectors.toList());
    }

    // SEARCH
    @GetMapping("/search")
    public List<Product> search(@RequestParam String keyword) {

        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(keyword.toLowerCase())
                        || p.getDescription().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    // PRICE RANGE
    @GetMapping("/price-range")
    public List<Product> priceRange(
            @RequestParam Double min,
            @RequestParam Double max) {

        return products.stream()
                .filter(p -> p.getPrice() >= min && p.getPrice() <= max)
                .collect(Collectors.toList());
    }

    // IN STOCK
    @GetMapping("/in-stock")
    public List<Product> inStock() {

        return products.stream()
                .filter(p -> p.getStockQuantity() > 0)
                .collect(Collectors.toList());
    }

    // ADD PRODUCT
    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {

        products.add(product);
        return new ResponseEntity<>(product, HttpStatus.CREATED);
    }

    // UPDATE PRODUCT
    @PutMapping("/{productId}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable Long productId,
            @RequestBody Product updated) {

        for (Product p : products) {
            if (p.getProductId().equals(productId)) {
                p.setName(updated.getName());
                p.setDescription(updated.getDescription());
                p.setPrice(updated.getPrice());
                p.setCategory(updated.getCategory());
                p.setStockQuantity(updated.getStockQuantity());
                p.setBrand(updated.getBrand());
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.notFound().build();
    }

    // UPDATE STOCK ONLY
    @PatchMapping("/{productId}/stock")
    public ResponseEntity<Product> updateStock(
            @PathVariable Long productId,
            @RequestParam int quantity) {

        for (Product p : products) {
            if (p.getProductId().equals(productId)) {
                p.setStockQuantity(quantity);
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE
    @DeleteMapping("/{productId}")
    public ResponseEntity<String> deleteProduct(
            @PathVariable Long productId) {

        boolean removed =
                products.removeIf(p -> p.getProductId().equals(productId));

        if (removed)
            return ResponseEntity.ok("Product deleted");
        else
            return ResponseEntity.notFound().build();
    }
}

