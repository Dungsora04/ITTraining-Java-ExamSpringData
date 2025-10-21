package com.example.springbootpractice.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ProductReqDTO {
    @NotBlank(message = "Product name cannot be blank")
    @Size(min = 2, max = 100, message = "Product name must be between 2 and 100 characters")
    private String productName;

    private String description;

    @Min(value = 0, message = "Price must be zero or greater")
    private double price;

    @NotNull(message = "must have category ID")
    private Long categoryId;
}
