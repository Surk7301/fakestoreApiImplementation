package com.suraj.fakeStore.gateway;

import com.suraj.fakeStore.dto.CategoryDTO;
import org.springframework.stereotype.Component;

@Component
public class FakeStoreCategoryGateway implements ICategoryGateway{

    @Override
    public CategoryDTO getAllCategories() {
        return null;
    }
}
