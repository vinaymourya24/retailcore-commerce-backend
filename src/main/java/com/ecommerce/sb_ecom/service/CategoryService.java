package com.ecommerce.sb_ecom.service;

import com.ecommerce.sb_ecom.model.Category;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface CategoryService {
    public List<Category> getAllCategory();
    public void createCategory(@RequestBody Category category);

    String deleteCategory(Long categoryId);
    String updateCategory(Long categoryId, Category category);
}
