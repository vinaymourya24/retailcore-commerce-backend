package com.ecommerce.sb_ecom.service;

import com.ecommerce.sb_ecom.Repositories.categoryRepository;
import com.ecommerce.sb_ecom.model.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
// import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.server.ResponseStatusException;

// import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryServiceImp implements CategoryService{
//    private Long nextId = 1L;
    @Autowired
    private categoryRepository categoryRepository;

    @Override
    public
     List<Category> getAllCategory(){
        return categoryRepository.findAll();
    }

    @Override
    public void createCategory(Category category){
        try {
//            category.setCategoryId(nextId++);
//        categories.add(category);
            categoryRepository.save(category);
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

@Override
public String deleteCategory(Long categoryId) {

    Category category = categoryRepository.findById(categoryId)
            .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Category not found"
            ));

    categoryRepository.delete(category);

    return "Category deleted Successfully";
}

@Override
public String updateCategory(Long categoryId, Category newCategory) {

    Category category = categoryRepository.findById(categoryId)
            .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Category not found"
            ));

    category.setCategoryName(newCategory.getCategoryName());

    categoryRepository.save(category);

    return "Category updated Successfully";
}
}
