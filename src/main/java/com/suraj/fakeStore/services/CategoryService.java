package com.suraj.fakeStore.services;

import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CategoryService implements ICategoryService {

    @Override
    public List<String> getAllCategories(){
        return List.of();
    }

}
