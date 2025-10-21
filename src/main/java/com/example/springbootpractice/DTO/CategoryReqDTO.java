package com.example.springbootpractice.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CategoryReqDTO {
    @NotBlank
    @Size(min = 1, max = 100, message = "Category name must be between 2 and 100 characters")
    private String categoryName;
}
