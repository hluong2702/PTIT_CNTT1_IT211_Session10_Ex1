package org.example.ptit_cntt1_it211_session10_ex1.controller;

import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.ptit_cntt1_it211_session10_ex1.dto.CartAddRequest;
import org.example.ptit_cntt1_it211_session10_ex1.entity.CartItem;
import org.example.ptit_cntt1_it211_session10_ex1.service.CartItemService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@Slf4j
public class CartController {
    private final CartItemService cartItemService;

    @PostMapping("/add")
    public CartItem addToCart(@Valid @RequestBody CartAddRequest request) {
        log.info("Incoming add cart API call: userId={}, productId={}, quantity={}",
                request.userId(), request.productId(), request.quantity());
        return cartItemService.addToCart(request);
    }

    @GetMapping("/{userId}")
    public List<CartItem> getCartByUserId(@PathVariable String userId) {
        log.info("Incoming get cart API call: userId={}", userId);
        return cartItemService.getByUserId(userId);
    }

    @GetMapping
    public List<CartItem> getAll() {
        log.info("Incoming get all cart items API call");
        return cartItemService.findAll();
    }

    @GetMapping("/item/{id}")
    public CartItem getById(@PathVariable Long id) {
        log.info("Incoming get cart item by id API call: id={}", id);
        return cartItemService.findById(id);
    }

    @PostMapping
    public CartItem create(@RequestBody CartItem cartItem) {
        log.info("Incoming create cart item API call: userId={}, productId={}, quantity={}",
                cartItem.getUserId(), cartItem.getProductId(), cartItem.getQuantity());
        return cartItemService.create(cartItem);
    }

    @PutMapping("/{id}")
    public CartItem update(@PathVariable Long id, @RequestBody CartItem payload) {
        log.info("Incoming update cart item API call: id={}", id);
        return cartItemService.update(id, payload);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        log.info("Incoming delete cart item API call: id={}", id);
        cartItemService.delete(id);
    }
}
