package com.ecommerce.sb_ecom.service;

import com.ecommerce.sb_ecom.model.Product;
import java.util.List;

public interface ProductService {
    Product addProduct(Long categoryId, Product product);
    Product getProductById(Long productId);
    List<Product> getAllProducts();
    Product updateProduct(Long productId, Product product);
    String deleteProduct(Long productId);
}