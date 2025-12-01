package com.huerto_hogar.huerto.hogar.dto.category;

import com.huerto_hogar.huerto.hogar.dto.product.ProductResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CategoryResponse {
    private String slug;
    private String name;
    private String description;
    private String image;
    private List<ProductResponse> products;
}
