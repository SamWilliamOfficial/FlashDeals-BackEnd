package com.ilisi.userservice.service;

import com.ilisi.userservice.bo.Category;
import com.ilisi.userservice.dto.CategoryDTO;
import org.springframework.stereotype.Service;

@Service
public class CategoryService {

    public Category toCategory(CategoryDTO category) {
        return Category.builder()
                .id(category.getId())
                .name(category.getName())
                .build();
    }

    CategoryDTO fromCategory(Category category) {
        return CategoryDTO.builder()
                .id(category.getId())
                .name(category.getName())
                .build();
    }
}
