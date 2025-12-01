package com.huerto_hogar.huerto.hogar.dto.order;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderStatusUpdateRequest {
    
    @NotBlank(message = "El estado es requerido")
    @Pattern(regexp = "pending|completed|cancelled", message = "El estado debe ser: pending, completed o cancelled")
    private String status;
}
