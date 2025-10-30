package com.ilisi.daomongodb.services;


import com.ilisi.daomongodb.BO.Category;
import com.ilisi.daomongodb.BO.Type;
import com.ilisi.daomongodb.dao.CategoryDao;
import com.ilisi.daomongodb.dao.TypeDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    @Autowired
    private CategoryDao categoryDao;
    @Autowired
    private TypeDao typeDao;

    public Category saveCategory(Category category, String typeId) {
        Optional<Type> type = typeDao.findById(typeId);
        if(type.isPresent()) {
            Category categoryToSave = new Category();
            categoryToSave.setName(category.getName());
            categoryToSave.setType(type.get());
            return categoryDao.save(category);
        }
        return null;
    }

    public List<Category> getAllCategories() {
        return categoryDao.findAll().stream().toList();
    }

    public List<Category> getCategoriesByTypeId(String typeId) {
        return categoryDao.findByTypeId(typeId);
    }
}
