package com.huerto_hogar.huerto.hogar.dto.product;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {
    private String id;
    private String name;
    private String category;
    private Integer stock;
    private String stockLabel;
    private BigDecimal price;
    private String description;
    private String image;
}
