package com.example.jewelry.repository;

import com.example.jewelry.model.Category;
import com.example.jewelry.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategory(Category category);
    Optional<Product> findBySlug(String slug);
}
