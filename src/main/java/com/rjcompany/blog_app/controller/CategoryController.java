package com.rjcompany.blog_app.controller;

import com.rjcompany.blog_app.service.CategoryService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/categories")
public class CategoryController {
    private final CategoryService categoryService;

    //constructor injection automatic
    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    public void createCategory(){
        this.categoryService.create();
    }
}
