package com.ilisi.userservice.service;

import com.ilisi.userservice.bo.Category;
import com.ilisi.userservice.bo.Type;
import com.ilisi.userservice.dao.MongodbDao;
import com.ilisi.userservice.dto.CategoryDTO;
import com.ilisi.userservice.dto.TypeDTO;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class TypeService {
    private MongodbDao mongoDBDao;
    private CategoryService categoryService;

    public List<TypeDTO> getAllTypes(){
        return mongoDBDao.getAllTypes()
                .stream()
                .map(type -> {
                    TypeDTO dto = fromType(type);
                    List<Category> categories = mongoDBDao.getCategoriesByTypeId(type.getId());
                    List<CategoryDTO> categoryDTOS = categories.stream()
                            .map(category -> categoryService.fromCategory(category))
                            .toList();
                    dto.setCategories(categoryDTOS);
                    return dto;
                })
                .toList();
    }

    public TypeDTO fromType(Type type){
        return TypeDTO.builder()
                .id(type.getId())
                .name(type.getName())
                .build();
    }
}
