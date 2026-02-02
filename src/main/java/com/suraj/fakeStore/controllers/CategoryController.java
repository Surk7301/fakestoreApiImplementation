package com.suraj.fakeStore.controllers;

import com.suraj.fakeStore.services.ICategoryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private ICategoryService categoryService;

    @GetMapping
    public String getAllCategories(){

    }
}
