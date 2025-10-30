package com.ilisi.daomongodb.Controllers;

import com.ilisi.daomongodb.BO.Category;
import com.ilisi.daomongodb.services.CategoryService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @PostMapping("/save/{typeId}")
    public ResponseEntity<Category> saveCategory(@RequestBody Category category, @PathVariable String typeId) {
        Category categorySaved = categoryService.saveCategory(category, typeId);

        if(categorySaved != null) {
            return ResponseEntity.ok(category);
        }
        return ResponseEntity.badRequest().build();
    }

    @GetMapping
    public List<Category> getAllTypes() {
        return categoryService.getAllCategories();
    }

    @GetMapping("/{typeId}")
    public List<Category> getCategoriesByTypeId(@PathVariable String typeId) {
        return categoryService.getCategoriesByTypeId(typeId);
    }
}
