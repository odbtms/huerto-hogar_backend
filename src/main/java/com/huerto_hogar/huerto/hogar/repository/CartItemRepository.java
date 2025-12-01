package com.huerto_hogar.huerto.hogar.repository;

import com.huerto_hogar.huerto.hogar.model.CartItem;
import com.huerto_hogar.huerto.hogar.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, UUID> {
    List<CartItem> findByUser(User user);
    Optional<CartItem> findByUserAndProductId(User user, String productId);
    void deleteByUser(User user);
    void deleteByUserAndProductId(User user, String productId);
}
