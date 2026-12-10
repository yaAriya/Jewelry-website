package com.example.jewelry.config;

import com.example.jewelry.model.Category;
import com.example.jewelry.model.Product;
import com.example.jewelry.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    @Profile("!postgres")
    CommandLineRunner seedProducts(ProductRepository productRepository) {
        return args -> {
            if (productRepository.count() > 0) {
                return;
            }

            productRepository.saveAll(List.of(
                    product("Silver Ring Minimal", "silver-ring-minimal", Category.RING, "39.00",
                            "Minimal silver ring for everyday wear.", "Sterling silver", "16-18", "https://picsum.photos/seed/ring1/800/800", true),
                    product("Pearl Drop Earrings", "pearl-drop-earrings", Category.EARRINGS, "55.00",
                            "Elegant earrings with pearl drop.", "Sterling silver, pearl", "One size", "https://picsum.photos/seed/earrings1/800/800", true),
                    product("Gold Plated Necklace", "gold-plated-necklace", Category.NECKLACE, "69.00",
                            "Delicate necklace with gold plating.", "Gold plated brass", "45 cm", "https://picsum.photos/seed/necklace1/800/800", true),
                    product("Twist Ring", "twist-ring", Category.RING, "45.00",
                            "Twisted band ring with polished finish.", "Sterling silver", "17-19", "https://picsum.photos/seed/ring2/800/800", true),
                    product("Hoop Earrings", "hoop-earrings", Category.EARRINGS, "42.00",
                            "Classic lightweight hoops.", "Stainless steel", "30 mm", "https://picsum.photos/seed/earrings2/800/800", true),
                    product("Pendant Necklace", "pendant-necklace", Category.NECKLACE, "59.00",
                            "Simple pendant necklace for layering.", "Sterling silver", "50 cm", "https://picsum.photos/seed/necklace2/800/800", false)
            ));
        };
    }

    private Product product(String name, String slug, Category category, String price,
                            String description, String material, String size, String imageUrl, boolean inStock) {
        Product p = new Product();
        p.setName(name);
        p.setSlug(slug);
        p.setCategory(category);
        p.setPrice(new BigDecimal(price));
        p.setDescription(description);
        p.setMaterial(material);
        p.setSize(size);
        p.setImageUrl(imageUrl);
        p.setInStock(inStock);
        return p;
    }
}
