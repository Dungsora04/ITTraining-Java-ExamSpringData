package com.example.springbootpractice.DTO;

import lombok.Data;
import java.util.Set;

@Data
public class CategoryDTO {
    private Long categoryId;
    private String categoryName;
    private Set<ProductDTO> products;
}
