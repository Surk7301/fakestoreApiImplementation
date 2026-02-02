package com.suraj.fakeStore.controllers;

import com.suraj.fakeStore.services.ICategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    @Autowired
    private ICategoryService categoryService;

//    CategoryController(ICategoryService _categoryService){ //Constructor injection
//        this.categoryService = _categoryService;
//    }

    @GetMapping
    public List<String> getAllCategories(){
        return this.categoryService.getAllCategories();

    }
}
