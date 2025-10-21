package com.example.springbootpractice.service;

import com.example.springbootpractice.DTO.ProductDTO;
import com.example.springbootpractice.DTO.ProductReqDTO;
import com.example.springbootpractice.model.Product;

import java.util.List;

public interface ProductService {
    ProductDTO createProduct(ProductReqDTO product);
    List<ProductDTO> getAllProducts();
    ProductDTO getProductById(Long id);
    ProductDTO updateProduct(Long id, Product productDetails);
    void deleteProduct(Long id);
}
