package com.huerto_hogar.huerto.hogar.dto.order;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequest {
    
    @NotEmpty(message = "Los items son requeridos")
    @Valid
    private List<OrderItemRequest> items;
    
    @NotNull(message = "El total es requerido")
    private BigDecimal total;
}
