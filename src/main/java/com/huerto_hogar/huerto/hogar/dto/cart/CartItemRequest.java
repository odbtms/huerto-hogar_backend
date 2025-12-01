package com.huerto_hogar.huerto.hogar.dto.cart;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartItemRequest {
    
    @NotBlank(message = "El ID del producto es requerido")
    private String productId;
    
    @NotBlank(message = "El nombre es requerido")
    private String nombre;
    
    @NotBlank(message = "El precio es requerido")
    private String precio;
    
    @NotNull(message = "El precio unitario es requerido")
    private BigDecimal precioUnitario;
    
    private String imagen;
    
    @NotNull(message = "La cantidad es requerida")
    @Min(value = 1, message = "La cantidad debe ser al menos 1")
    private Integer cantidad;
    
    @NotNull(message = "El stock máximo es requerido")
    private Integer stockMax;
}
