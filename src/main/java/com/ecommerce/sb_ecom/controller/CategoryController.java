package com.ecommerce.sb_ecom.controller;


import com.ecommerce.sb_ecom.model.Category;
import com.ecommerce.sb_ecom.service.CategoryService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api")
public class CategoryController {


    private final CategoryService categoryService;


    public CategoryController(CategoryService categoryService){
        this.categoryService = categoryService;
    }


    // GET ALL CATEGORIES

    @GetMapping("/public/categories")
    public ResponseEntity<List<Category>> getAllCategory(){

        List<Category> categories =
                categoryService.getAllCategory();

        return new ResponseEntity<>(
                categories,
                HttpStatus.OK
        );
    }



    // CREATE CATEGORY
    @PostMapping("/public/categories")
    public ResponseEntity<String> createCategory(
            @RequestBody Category category){

        categoryService.createCategory(category);

        return new ResponseEntity<>(
                "Category added Successfully",
                HttpStatus.CREATED
        );
    }




    // DELETE CATEGORY

    @DeleteMapping("/admin/categories/{categoryId}")
    public ResponseEntity<String> deleteCategory(
            @PathVariable Long categoryId){

        try{

            String status =
                    categoryService.deleteCategory(categoryId);

            return new ResponseEntity<>(
                    status,
                    HttpStatus.OK
            );

        }
        catch(Exception e){

            return new ResponseEntity<>(
                    e.getMessage(),
                    HttpStatus.NOT_FOUND
            );

        }
    }





    // UPDATE CATEGORY

    @PutMapping("/admin/categories/{categoryId}")
    public ResponseEntity<String> updateCategory(
            @PathVariable Long categoryId,
            @RequestBody Category category){


        try{

            String status =
                    categoryService.updateCategory(
                            categoryId,
                            category
                    );


            return new ResponseEntity<>(
                    status,
                    HttpStatus.OK
            );

        }
        catch(Exception e){

            return new ResponseEntity<>(
                    e.getMessage(),
                    HttpStatus.NOT_FOUND
            );

        }

    }


}