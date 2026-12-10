package com.example.jewelry.dto;

import com.example.jewelry.model.Category;
import java.math.BigDecimal;

public class ProductResponse {
    private Long id;
    private String name;
    private String slug;
    private Category category;
    private BigDecimal price;
    private String description;
    private String material;
    private String size;
    private String imageUrl;
    private boolean inStock;

    public ProductResponse() {}

    public ProductResponse(Long id, String name, String slug, Category category, BigDecimal price,
                           String description, String material, String size, String imageUrl, boolean inStock) {
        this.id = id;
        this.name = name;
        this.slug = slug;
        this.category = category;
        this.price = price;
        this.description = description;
        this.material = material;
        this.size = size;
        this.imageUrl = imageUrl;
        this.inStock = inStock;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSlug() { return slug; }
    public void setSlug(String slug) { this.slug = slug; }
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getMaterial() { return material; }
    public void setMaterial(String material) { this.material = material; }
    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public boolean isInStock() { return inStock; }
    public void setInStock(boolean inStock) { this.inStock = inStock; }
}
