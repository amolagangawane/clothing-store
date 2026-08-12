package com.clothing.store.repository;

import com.clothing.store.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findBySessionId(String sessionId);
    Optional<CartItem> findBySessionIdAndProductIdAndSizeAndColor(
            String sessionId, Long productId, String size, String color);
    void deleteBySessionId(String sessionId);
    void deleteByIdAndSessionId(Long id, String sessionId);
}
