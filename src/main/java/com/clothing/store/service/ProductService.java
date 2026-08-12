package com.clothing.store.service;

import com.clothing.store.dto.ProductDTO;
import com.clothing.store.exception.ResourceNotFoundException;
import com.clothing.store.model.Product;
import com.clothing.store.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
//@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    @Qualifier("Second")
    private final TestQualifier testQualifier;

    public ProductService(ProductRepository productRepository, TestQualifier testQualifier) {
        this.productRepository = productRepository;
        this.testQualifier = testQualifier;
    }

    public List<ProductDTO> getAllProducts() {
        return productRepository.findByActiveTrue()
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public ProductDTO getProductById(Long id) {
        return toDTO(findProductOrThrow(id));
    }

    public List<ProductDTO> searchProducts(String keyword) {
        return productRepository.searchByKeyword(keyword)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<ProductDTO> filterProducts(String category, String type, String brand,
                                           BigDecimal minPrice, BigDecimal maxPrice) {
        return productRepository.findByFilters(category, type, brand, minPrice, maxPrice)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<ProductDTO> getByCategory(String category) {
        return productRepository.findByCategoryIgnoreCaseAndActiveTrue(category)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Transactional
    public ProductDTO createProduct(ProductDTO dto) {
        Product product = toEntity(dto);
        return toDTO(productRepository.save(product));
    }

    @Transactional
    public ProductDTO updateProduct(Long id, ProductDTO dto) {
        Product product = findProductOrThrow(id);
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setCategory(dto.getCategory());
        product.setType(dto.getType());
        product.setBrand(dto.getBrand());
        product.setAvailableSizes(dto.getAvailableSizes());
        product.setAvailableColors(dto.getAvailableColors());
        product.setStockQuantity(dto.getStockQuantity());
        product.setImageUrl(dto.getImageUrl());
        product.setActive(dto.isActive());
        return toDTO(productRepository.save(product));
    }

    @Transactional
    public void deleteProduct(Long id) {
        Product product = findProductOrThrow(id);
        product.setActive(false); // soft delete
        productRepository.save(product);
    }

    public List<ProductDTO> getLowStockProducts(int threshold) {
        return productRepository.findByStockQuantityLessThanAndActiveTrue(threshold)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    private Product findProductOrThrow(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }

    private ProductDTO toDTO(Product p) {
        return ProductDTO.builder()
                .id(p.getId())
                .name(p.getName())
                .description(p.getDescription())
                .price(p.getPrice())
                .category(p.getCategory())
                .type(p.getType())
                .brand(p.getBrand())
                .availableSizes(p.getAvailableSizes())
                .availableColors(p.getAvailableColors())
                .stockQuantity(p.getStockQuantity())
                .imageUrl(p.getImageUrl())
                .active(p.isActive())
                .build();
    }

    private Product toEntity(ProductDTO dto) {
        return Product.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .category(dto.getCategory())
                .type(dto.getType())
                .brand(dto.getBrand())
                .availableSizes(dto.getAvailableSizes())
                .availableColors(dto.getAvailableColors())
                .stockQuantity(dto.getStockQuantity())
                .imageUrl(dto.getImageUrl())
                .active(true)
                .build();
    }
}
