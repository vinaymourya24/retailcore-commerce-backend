package com.ecommerce.sb_ecom.service;

import com.ecommerce.sb_ecom.Repositories.productRepository;
import com.ecommerce.sb_ecom.Repositories.categoryRepository;
import com.ecommerce.sb_ecom.model.Product;
import com.ecommerce.sb_ecom.model.Category;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private productRepository productRepository;

    @Autowired
    private categoryRepository categoryRepository;

    @Override
    public Product addProduct(Long categoryId, Product product) {

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Category not found"));

        product.setCategory(category);

        return productRepository.save(product);
    }

    @Override
    public Product getProductById(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Product not found"));
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product updateProduct(Long productId, Product newProduct) {

        Product existingProduct = getProductById(productId);

        existingProduct.setProductName(newProduct.getProductName());
        existingProduct.setDescription(newProduct.getDescription());
        existingProduct.setImage(newProduct.getImage());
        existingProduct.setQuantity(newProduct.getQuantity());
        existingProduct.setPrice(newProduct.getPrice());
        existingProduct.setDiscount(newProduct.getDiscount());
        existingProduct.setSpecialPrice(newProduct.getSpecialPrice());

        return productRepository.save(existingProduct);
    }

    @Override
    public String deleteProduct(Long productId) {

        Product product = getProductById(productId);

        productRepository.delete(product);

        return "Product deleted successfully";
    }
}