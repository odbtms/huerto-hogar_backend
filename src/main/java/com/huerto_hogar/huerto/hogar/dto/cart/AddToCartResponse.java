package com.huerto_hogar.huerto.hogar.dto.cart;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddToCartResponse {
    private String status; // "added", "partial", "out-of-stock", "invalid"
    private Integer addedQuantity;
    private Integer remainingStock;
    private CartResponse cart;
}
