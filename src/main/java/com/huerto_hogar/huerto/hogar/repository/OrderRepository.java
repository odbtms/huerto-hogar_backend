package com.huerto_hogar.huerto.hogar.repository;

import com.huerto_hogar.huerto.hogar.model.Order;
import com.huerto_hogar.huerto.hogar.model.OrderStatus;
import com.huerto_hogar.huerto.hogar.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface OrderRepository extends JpaRepository<Order, UUID> {
    List<Order> findByUser(User user);
    
    List<Order> findByStatus(OrderStatus status);
    
    @Query("SELECT o FROM Order o WHERE (:status IS NULL OR o.status = :status) " +
           "AND (:userId IS NULL OR o.user.id = :userId) " +
           "AND (:from IS NULL OR o.createdAt >= :from) " +
           "AND (:to IS NULL OR o.createdAt <= :to) " +
           "ORDER BY o.createdAt DESC")
    List<Order> findByFilters(@Param("status") OrderStatus status, 
                               @Param("userId") UUID userId,
                               @Param("from") LocalDateTime from,
                               @Param("to") LocalDateTime to);
}
