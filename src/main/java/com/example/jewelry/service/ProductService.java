package com.example.jewelry.service;

import com.example.jewelry.dto.ProductResponse;
import com.example.jewelry.exception.ResourceNotFoundException;
import com.example.jewelry.model.Category;
import com.example.jewelry.model.Product;
import com.example.jewelry.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductResponse> getProducts(Category category) {
        List<Product> products = (category == null)
                ? productRepository.findAll()
                : productRepository.findByCategory(category);
        return products.stream().map(this::toResponse).toList();
    }

    public ProductResponse getProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
        return toResponse(product);
    }

    public ProductResponse getProductBySlug(String slug) {
        Product product = productRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + slug));
        return toResponse(product);
    }

    private ProductResponse toResponse(Product p) {
        return new ProductResponse(
                p.getId(),
                p.getName(),
                p.getSlug(),
                p.getCategory(),
                p.getPrice(),
                p.getDescription(),
                p.getMaterial(),
                p.getSize(),
                p.getImageUrl(),
                p.isInStock()
        );
    }
}
