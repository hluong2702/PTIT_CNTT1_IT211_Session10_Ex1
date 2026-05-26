package org.example.ptit_cntt1_it211_session10_ex1.repository;

import java.util.List;
import java.util.Optional;
import org.example.ptit_cntt1_it211_session10_ex1.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    Optional<CartItem> findByUserIdAndProductId(String userId, String productId);

    List<CartItem> findByUserId(String userId);
}
