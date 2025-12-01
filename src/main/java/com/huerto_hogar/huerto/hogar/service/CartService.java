package com.huerto_hogar.huerto.hogar.service;

import com.huerto_hogar.huerto.hogar.dto.cart.*;
import com.huerto_hogar.huerto.hogar.exception.NotFoundException;
import com.huerto_hogar.huerto.hogar.model.CartItem;
import com.huerto_hogar.huerto.hogar.model.User;
import com.huerto_hogar.huerto.hogar.repository.CartItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartItemRepository cartItemRepository;

    public CartResponse getCart(User user) {
        List<CartItem> items = cartItemRepository.findByUser(user);
        return buildCartResponse(items);
    }

    @Transactional
    public AddToCartResponse addItem(User user, CartItemRequest request) {
        Optional<CartItem> existingItem = cartItemRepository.findByUserAndProductId(user, request.getProductId());

        int requestedQuantity = request.getCantidad();
        int stockMax = request.getStockMax();

        if (stockMax <= 0) {
            return AddToCartResponse.builder()
                    .status("out-of-stock")
                    .addedQuantity(0)
                    .remainingStock(0)
                    .cart(getCart(user))
                    .build();
        }

        int currentQuantity = existingItem.map(CartItem::getCantidad).orElse(0);
        int availableToAdd = stockMax - currentQuantity;

        if (availableToAdd <= 0) {
            return AddToCartResponse.builder()
                    .status("out-of-stock")
                    .addedQuantity(0)
                    .remainingStock(0)
                    .cart(getCart(user))
                    .build();
        }

        int quantityToAdd = Math.min(requestedQuantity, availableToAdd);
        String status = quantityToAdd < requestedQuantity ? "partial" : "added";

        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            item.setCantidad(currentQuantity + quantityToAdd);
            cartItemRepository.save(item);
        } else {
            CartItem newItem = CartItem.builder()
                    .user(user)
                    .productId(request.getProductId())
                    .nombre(request.getNombre())
                    .precio(request.getPrecio())
                    .precioUnitario(request.getPrecioUnitario())
                    .imagen(request.getImagen())
                    .cantidad(quantityToAdd)
                    .stockMax(request.getStockMax())
                    .build();
            cartItemRepository.save(newItem);
        }

        return AddToCartResponse.builder()
                .status(status)
                .addedQuantity(quantityToAdd)
                .remainingStock(stockMax - currentQuantity - quantityToAdd)
                .cart(getCart(user))
                .build();
    }

    @Transactional
    public CartResponse updateItemQuantity(User user, String productId, CartItemUpdateRequest request) {
        CartItem item = cartItemRepository.findByUserAndProductId(user, productId)
                .orElseThrow(() -> new NotFoundException("Item no encontrado en el carrito"));

        int newQuantity = Math.min(request.getCantidad(), item.getStockMax());
        item.setCantidad(newQuantity);
        cartItemRepository.save(item);

        return getCart(user);
    }

    @Transactional
    public CartResponse removeItem(User user, String productId) {
        CartItem item = cartItemRepository.findByUserAndProductId(user, productId)
                .orElseThrow(() -> new NotFoundException("Item no encontrado en el carrito"));

        cartItemRepository.delete(item);
        return getCart(user);
    }

    @Transactional
    public void clearCart(User user) {
        List<CartItem> items = cartItemRepository.findByUser(user);
        cartItemRepository.deleteAll(items);
    }

    private CartResponse buildCartResponse(List<CartItem> items) {
        List<CartItemResponse> itemResponses = items.stream()
                .map(item -> CartItemResponse.builder()
                        .productId(item.getProductId())
                        .nombre(item.getNombre())
                        .precio(item.getPrecio())
                        .precioUnitario(item.getPrecioUnitario())
                        .imagen(item.getImagen())
                        .cantidad(item.getCantidad())
                        .build())
                .collect(Collectors.toList());

        BigDecimal total = items.stream()
                .map(item -> item.getPrecioUnitario().multiply(BigDecimal.valueOf(item.getCantidad())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        int itemCount = items.stream()
                .mapToInt(CartItem::getCantidad)
                .sum();

        return CartResponse.builder()
                .items(itemResponses)
                .itemCount(itemCount)
                .total(total)
                .build();
    }
}
