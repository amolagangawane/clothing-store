package com.clothing.store;

import com.clothing.store.model.Product;
import com.clothing.store.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final ProductRepository productRepository;

    @Override
    public void run(String... args) {
        if (productRepository.count() > 0) return;

        productRepository.saveAll(List.of(
            Product.builder()
                .name("Classic White Tee").description("100% cotton classic fit")
                .price(new BigDecimal("19.99")).category("Unisex").type("T-Shirt")
                .brand("BasicsWear").availableSizes(List.of("XS","S","M","L","XL"))
                .availableColors(List.of("White","Black","Grey")).stockQuantity(100).active(true).build(),

            Product.builder()
                .name("Slim Fit Jeans").description("Stretch denim slim fit jeans")
                .price(new BigDecimal("59.99")).category("Men").type("Jeans")
                .brand("DenimCo").availableSizes(List.of("30","32","34","36"))
                .availableColors(List.of("Blue","Black")).stockQuantity(50).active(true).build(),

            Product.builder()
                .name("Floral Summer Dress").description("Light floral print sundress")
                .price(new BigDecimal("44.99")).category("Women").type("Dress")
                .brand("BloomStyle").availableSizes(List.of("XS","S","M","L"))
                .availableColors(List.of("Pink","Yellow","Blue")).stockQuantity(30).active(true).build(),

            Product.builder()
                .name("Puffer Jacket").description("Warm puffer jacket for winter")
                .price(new BigDecimal("89.99")).category("Unisex").type("Jacket")
                .brand("NorthWear").availableSizes(List.of("S","M","L","XL","XXL"))
                .availableColors(List.of("Navy","Olive","Black")).stockQuantity(25).active(true).build(),

            Product.builder()
                .name("Kids Dinosaur Hoodie").description("Cozy hoodie with dino print")
                .price(new BigDecimal("29.99")).category("Kids").type("Hoodie")
                .brand("TinyThreads").availableSizes(List.of("2T","3T","4T","5T","6T"))
                .availableColors(List.of("Green","Red")).stockQuantity(40).active(true).build()
        ));

        System.out.println("✅ Sample clothing data loaded.");
    }
}
