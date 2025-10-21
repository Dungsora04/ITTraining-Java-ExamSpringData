package com.example.springbootpractice.service;

import com.example.springbootpractice.DTO.CategoryDTO;
import com.example.springbootpractice.DTO.CategoryReqDTO;
import com.example.springbootpractice.model.Category;

import java.util.List;

public interface CategoryService {
    CategoryDTO createCategory(CategoryReqDTO category);
    List<CategoryDTO> getAllCategories();
    CategoryDTO getCategoryById(Long id);
    CategoryDTO updateCategory(Long id, Category categoryDetails);
    void deleteCategory(Long id);
}
