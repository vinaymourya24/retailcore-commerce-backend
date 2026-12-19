package com.ecommerce.sb_ecom.controller;

import com.ecommerce.sb_ecom.model.Product;
import com.ecommerce.sb_ecom.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService productService;

    // Add product
    @PostMapping("/public/categories/{categoryId}/products")
    public ResponseEntity<Product> addProduct(
            @PathVariable Long categoryId,
            @RequestBody Product product) {

        Product savedProduct = productService.addProduct(categoryId, product);

        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
    }

    // Get all products
    @GetMapping("/public/products")
    public ResponseEntity<List<Product>> getAllProducts() {

        List<Product> products = productService.getAllProducts();

        return new ResponseEntity<>(products, HttpStatus.OK);
    }

    // Get product by ID
    @GetMapping("/public/products/{productId}")
    public ResponseEntity<Product> getProductById(
            @PathVariable Long productId) {

        Product product = productService.getProductById(productId);

        return new ResponseEntity<>(product, HttpStatus.OK);
    }

    // Update product
    @PutMapping("/admin/products/{productId}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable Long productId,
            @RequestBody Product product) {

        Product updatedProduct =
                productService.updateProduct(productId, product);

        return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
    }

    // Delete product
    @DeleteMapping("/admin/products/{productId}")
    public ResponseEntity<String> deleteProduct(
            @PathVariable Long productId) {

        String status = productService.deleteProduct(productId);

        return new ResponseEntity<>(status, HttpStatus.OK);
    }
}