package com.example.midtermSandu.service;

import com.example.midtermSandu.model.Category;
import com.example.midtermSandu.repository.CategoryRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepo categoryRepo;

    public List<Category> getAllCategories() {
        return categoryRepo.findAll();
    }

    public Category getCategoriesById(Long id) {
        return categoryRepo.findById(id)
                .orElseThrow(() -> new RuntimeException(id + "This category not found!"));
    }

    public Category createCategory(Category category) {
        return categoryRepo.save(category);
    }

    public Category updateCategory(Long id, Category category) {
        Category existing = categoryRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));

        existing.setName(category.getName());
        return categoryRepo.save(existing);
    }

    public void deleteCategoryById(Long id) {
        Category category = categoryRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Category with id " + id + " not found!"));
        categoryRepo.delete(category);
    }
}