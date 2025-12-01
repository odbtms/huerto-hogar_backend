package com.huerto_hogar.huerto.hogar.dto.cart;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartItemResponse {
    private String productId;
    private String nombre;
    private String precio;
    private BigDecimal precioUnitario;
    private String imagen;
    private Integer cantidad;
}
