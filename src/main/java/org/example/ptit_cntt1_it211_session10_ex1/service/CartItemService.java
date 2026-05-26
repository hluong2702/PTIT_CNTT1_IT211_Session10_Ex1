package org.example.ptit_cntt1_it211_session10_ex1.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.ptit_cntt1_it211_session10_ex1.dto.CartAddRequest;
import org.example.ptit_cntt1_it211_session10_ex1.entity.CartItem;
import org.example.ptit_cntt1_it211_session10_ex1.repository.CartItemRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartItemService {
    private final CartItemRepository cartItemRepository;

    public CartItem addToCart(CartAddRequest request) {
        log.info("Add to cart request: userId={}, productId={}, quantity={}",
                request.userId(), request.productId(), request.quantity());

        CartItem savedItem = cartItemRepository.findByUserIdAndProductId(request.userId(), request.productId())
                .map(existing -> {
                    existing.setQuantity(existing.getQuantity() + request.quantity());
                    log.info("Cart item exists. Increase quantity: userId={}, productId={}, newQuantity={}",
                            existing.getUserId(), existing.getProductId(), existing.getQuantity());
                    return cartItemRepository.save(existing);
                })
                .orElseGet(() -> {
                    CartItem item = CartItem.builder()
                            .userId(request.userId())
                            .productId(request.productId())
                            .quantity(request.quantity())
                            .build();
                    log.info("Create new cart item: userId={}, productId={}, quantity={}",
                            item.getUserId(), item.getProductId(), item.getQuantity());
                    return cartItemRepository.save(item);
                });

        log.info("Add to cart success: id={}, userId={}, productId={}, quantity={}",
                savedItem.getId(), savedItem.getUserId(), savedItem.getProductId(), savedItem.getQuantity());
        return savedItem;
    }

    public List<CartItem> getByUserId(String userId) {
        log.info("Get cart by userId={}", userId);
        List<CartItem> items = cartItemRepository.findByUserId(userId);
        log.info("Get cart success: userId={}, itemCount={}", userId, items.size());
        return items;
    }

    public List<CartItem> findAll() {
        log.info("Get all cart items");
        return cartItemRepository.findAll();
    }

    public CartItem findById(Long id) {
        log.info("Get cart item by id={}", id);
        return cartItemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cart item not found with id: " + id));
    }

    public CartItem create(CartItem cartItem) {
        log.info("Create cart item directly: userId={}, productId={}, quantity={}",
                cartItem.getUserId(), cartItem.getProductId(), cartItem.getQuantity());
        return cartItemRepository.save(cartItem);
    }

    public CartItem update(Long id, CartItem payload) {
        log.info("Update cart item: id={}", id);
        CartItem existing = findById(id);
        existing.setUserId(payload.getUserId());
        existing.setProductId(payload.getProductId());
        existing.setQuantity(payload.getQuantity());
        return cartItemRepository.save(existing);
    }

    public void delete(Long id) {
        log.info("Delete cart item: id={}", id);
        if (!cartItemRepository.existsById(id)) {
            throw new IllegalArgumentException("Cart item not found with id: " + id);
        }
        cartItemRepository.deleteById(id);
    }
}
