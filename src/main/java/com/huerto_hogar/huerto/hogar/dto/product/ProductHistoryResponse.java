package com.huerto_hogar.huerto.hogar.dto.product;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductHistoryResponse {
    private String id;
    private String name;
    private String category;
    private LocalDateTime deletedAt;
}
