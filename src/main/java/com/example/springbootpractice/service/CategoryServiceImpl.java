package com.example.springbootpractice.service;

import com.example.springbootpractice.DTO.CategoryDTO;
import com.example.springbootpractice.DTO.CategoryReqDTO;
import com.example.springbootpractice.DTO.ProductDTO;
import com.example.springbootpractice.exception.ResourceNotFoundException;
import com.example.springbootpractice.model.Category;
import com.example.springbootpractice.model.Product;
import com.example.springbootpractice.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    @Transactional
    public CategoryDTO createCategory(CategoryReqDTO categoryDetails) {
        Category category = new Category();
        category.setCategoryName(categoryDetails.getCategoryName());

        Category savedCategory = categoryRepository.save(category);
        return convertToCategoryDTO(savedCategory);
    }

    @Override
    public List<CategoryDTO> getAllCategories() {
        return categoryRepository.findAll().stream()
                .map(this::convertToCategoryDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CategoryDTO getCategoryById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
        return convertToCategoryDTO(category);
    }

    @Override
    @Transactional
    public CategoryDTO updateCategory(Long id, Category categoryDetails) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
        category.setCategoryName(categoryDetails.getCategoryName());
        categoryRepository.save(category);
        return convertToCategoryDTO(category);
    }

    @Override
    @Transactional
    public void deleteCategory(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
        categoryRepository.delete(category);
    }






    private CategoryDTO convertToCategoryDTO(Category category) {
        CategoryDTO categoryDTO = new CategoryDTO();
        categoryDTO.setCategoryId(category.getCategoryId());
        categoryDTO.setCategoryName(category.getCategoryName());

        if (category.getProducts() != null) {
            categoryDTO.setProducts(
                    category.getProducts().stream()
                            .map(this::convertToProductDTO)
                            .collect(Collectors.toSet())
            );
        } else {
            categoryDTO.setProducts(Collections.emptySet());
        }
        return categoryDTO;
    }

    private ProductDTO convertToProductDTO(Product product) {
        ProductDTO productDTO = new ProductDTO();
        productDTO.setProductId(product.getProductId());
        productDTO.setProductName(product.getProductName());
        productDTO.setDescription(product.getDescription());
        productDTO.setPrice(product.getPrice());
        productDTO.setCategoryName(product.getCategory().getCategoryName());
        return productDTO;
    }
}
