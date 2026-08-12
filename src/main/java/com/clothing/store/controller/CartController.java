package com.clothing.store.controller;

import com.clothing.store.dto.ApiResponse;
import com.clothing.store.dto.CartItemRequestDTO;
import com.clothing.store.model.CartItem;
import com.clothing.store.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @GetMapping("/{sessionId}")
    public ResponseEntity<ApiResponse<List<CartItem>>> getCart(@PathVariable String sessionId) {
        return ResponseEntity.ok(ApiResponse.success("Cart items", cartService.getCart(sessionId)));
    }

    @PostMapping("/{sessionId}")
    public ResponseEntity<ApiResponse<CartItem>> addToCart(@PathVariable String sessionId,
                                                            @Valid @RequestBody CartItemRequestDTO request) {
        return ResponseEntity.ok(ApiResponse.success("Item added to cart",
                cartService.addToCart(sessionId, request)));
    }

    @PatchMapping("/{sessionId}/items/{itemId}")
    public ResponseEntity<ApiResponse<CartItem>> updateItem(@PathVariable String sessionId,
                                                             @PathVariable Long itemId,
                                                             @RequestBody Map<String, Integer> body) {
        CartItem updated = cartService.updateCartItem(sessionId, itemId, body.get("quantity"));
        return ResponseEntity.ok(ApiResponse.success("Cart item updated", updated));
    }

    @DeleteMapping("/{sessionId}/items/{itemId}")
    public ResponseEntity<ApiResponse<Void>> removeItem(@PathVariable String sessionId,
                                                         @PathVariable Long itemId) {
        cartService.removeFromCart(sessionId, itemId);
        return ResponseEntity.ok(ApiResponse.success("Item removed from cart", null));
    }

    @DeleteMapping("/{sessionId}")
    public ResponseEntity<ApiResponse<Void>> clearCart(@PathVariable String sessionId) {
        cartService.clearCart(sessionId);
        return ResponseEntity.ok(ApiResponse.success("Cart cleared", null));
    }
}
