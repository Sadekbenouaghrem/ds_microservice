package com.sdiig.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    @GetMapping
    public List<Product> getAllProducts(@RequestParam(required = false) String category) {
        System.out.println("🔍 getAllProducts called - category: " + category);
        if (category != null && !category.isEmpty()) {
            return productRepository.findByCategory(category);
        }
        List<Product> products = productRepository.findAll();
        System.out.println("📦 Found " + products.size() + " products");
        return products;
    }

    @GetMapping("/health")
    public String health() {
        return "UP";
    }

    @GetMapping("/count")
    public long countProducts() {
        long count = productRepository.count();
        System.out.println("📊 Total products in DB: " + count);
        return count;
    }

    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        System.out.println("✅ Creating product: " + product.getName());
        return productRepository.save(product);
    }
}