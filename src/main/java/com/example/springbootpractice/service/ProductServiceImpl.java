package com.example.springbootpractice.service;

import com.example.springbootpractice.DTO.ProductDTO;
import com.example.springbootpractice.DTO.ProductReqDTO;
import com.example.springbootpractice.exception.ResourceNotFoundException;
import com.example.springbootpractice.model.Category;
import com.example.springbootpractice.model.Product;
import com.example.springbootpractice.repository.CategoryRepository;
import com.example.springbootpractice.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    @Override
    @Transactional
    public ProductDTO createProduct(ProductReqDTO productRequest) {
        Category category = categoryRepository.findById(productRequest.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        Product product = new Product();
        product.setProductName(productRequest.getProductName());
        product.setDescription(productRequest.getDescription());
        product.setPrice(productRequest.getPrice());

        product.setCategory(category);
        if (category.getProducts() == null) {
            category.setProducts(new HashSet<>());
        }

        category.getProducts().add(product);

        Product savedProduct = productRepository.save(product);
        return convertToProductDTO(savedProduct);
    }

    @Override
    public List<ProductDTO> getAllProducts() {
        return productRepository.findAll()
                .stream() // Convert the list to a stream
                .map(this::convertToProductDTO) // Map each Product to a ProductDTO
                .collect(Collectors.toList()); // Collect the results back into a List
    }

    @Override
    public ProductDTO getProductById(Long id) {
        Product product =  productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        return convertToProductDTO(product);
    }

    @Override
    @Transactional
    public ProductDTO updateProduct(Long id, Product productDetails) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        product.setProductName(productDetails.getProductName());
        product.setDescription(productDetails.getDescription());
        product.setPrice(productDetails.getPrice());
        productRepository.save(product);
        return convertToProductDTO(product);
    }

    @Override
    @Transactional
    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        productRepository.delete(product);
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
