package com.api.backend.service.impl;

import com.api.backend.entity.Category;
import com.api.backend.model.CategoryDto;
import com.api.backend.repository.CategoryRepository;
import com.api.backend.service.ICategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl implements ICategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public void insertCategory(CategoryDto categoryDto) {
        Category category = new Category();
        category.setName(categoryDto.getName());

        if(categoryDto.getId() != null && categoryDto.getId() > 0){
            category.setId(categoryDto.getId());
        }

        categoryRepository.save(category);
    }
}
