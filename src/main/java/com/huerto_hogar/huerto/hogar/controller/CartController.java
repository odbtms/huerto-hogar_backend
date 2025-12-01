package com.huerto_hogar.huerto.hogar.controller;

import com.huerto_hogar.huerto.hogar.dto.cart.*;
import com.huerto_hogar.huerto.hogar.model.User;
import com.huerto_hogar.huerto.hogar.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @GetMapping
    public ResponseEntity<CartResponse> getCart(@AuthenticationPrincipal User user) {
        CartResponse cart = cartService.getCart(user);
        return ResponseEntity.ok(cart);
    }

    @PostMapping("/items")
    public ResponseEntity<AddToCartResponse> addItem(
            @AuthenticationPrincipal User user,
            @Valid @RequestBody CartItemRequest request) {
        AddToCartResponse response = cartService.addItem(user, request);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/items/{productId}")
    public ResponseEntity<Map<String, CartResponse>> updateItem(
            @AuthenticationPrincipal User user,
            @PathVariable String productId,
            @Valid @RequestBody CartItemUpdateRequest request) {
        CartResponse cart = cartService.updateItemQuantity(user, productId, request);
        return ResponseEntity.ok(Map.of("cart", cart));
    }

    @DeleteMapping("/items/{productId}")
    public ResponseEntity<Map<String, CartResponse>> removeItem(
            @AuthenticationPrincipal User user,
            @PathVariable String productId) {
        CartResponse cart = cartService.removeItem(user, productId);
        return ResponseEntity.ok(Map.of("cart", cart));
    }

    @DeleteMapping
    public ResponseEntity<Void> clearCart(@AuthenticationPrincipal User user) {
        cartService.clearCart(user);
        return ResponseEntity.noContent().build();
    }
}
