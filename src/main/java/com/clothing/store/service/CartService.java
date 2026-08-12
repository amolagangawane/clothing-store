package com.clothing.store.service;

import com.clothing.store.dto.CartItemRequestDTO;
import com.clothing.store.exception.BadRequestException;
import com.clothing.store.exception.ResourceNotFoundException;
import com.clothing.store.model.CartItem;
import com.clothing.store.model.Product;
import com.clothing.store.repository.CartRepository;
import com.clothing.store.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public List<CartItem> getCart(String sessionId) {
        return cartRepository.findBySessionId(sessionId);
    }

    @Transactional
    public CartItem addToCart(String sessionId, CartItemRequestDTO request) {
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        if (!product.isActive()) {
            throw new BadRequestException("Product is not available");
        }

        if (product.getStockQuantity() < request.getQuantity()) {
            throw new BadRequestException("Insufficient stock. Available: " + product.getStockQuantity());
        }

        String size = request.getSize() != null ? request.getSize() : "";
        String color = request.getColor() != null ? request.getColor() : "";

        Optional<CartItem> existing = cartRepository
                .findBySessionIdAndProductIdAndSizeAndColor(sessionId, request.getProductId(), size, color);

        if (existing.isPresent()) {
            CartItem item = existing.get();
            item.setQuantity(item.getQuantity() + request.getQuantity());
            return cartRepository.save(item);
        }

        CartItem item = CartItem.builder()
                .sessionId(sessionId)
                .product(product)
                .quantity(request.getQuantity())
                .size(size)
                .color(color)
                .unitPrice(product.getPrice())
                .build();

        return cartRepository.save(item);
    }

    @Transactional
    public CartItem updateCartItem(String sessionId, Long itemId, int quantity) {
        CartItem item = cartRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));

        if (!item.getSessionId().equals(sessionId)) {
            throw new BadRequestException("Item does not belong to this cart");
        }

        if (quantity <= 0) {
            cartRepository.delete(item);
            return null;
        }

        item.setQuantity(quantity);
        return cartRepository.save(item);
    }

    @Transactional
    public void removeFromCart(String sessionId, Long itemId) {
        cartRepository.deleteByIdAndSessionId(itemId, sessionId);
    }

    @Transactional
    public void clearCart(String sessionId) {
        cartRepository.deleteBySessionId(sessionId);
    }
}
