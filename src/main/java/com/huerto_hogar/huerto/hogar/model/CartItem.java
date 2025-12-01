package com.huerto_hogar.huerto.hogar.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "cart_items")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String productId;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String precio;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precioUnitario;

    private String imagen;

    @Column(nullable = false)
    private Integer cantidad;

    @Column(nullable = false)
    private Integer stockMax;
}
