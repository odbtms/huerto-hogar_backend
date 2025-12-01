package com.huerto_hogar.huerto.hogar.service;

import com.huerto_hogar.huerto.hogar.dto.category.CategoryResponse;
import com.huerto_hogar.huerto.hogar.dto.product.ProductResponse;
import com.huerto_hogar.huerto.hogar.exception.NotFoundException;
import com.huerto_hogar.huerto.hogar.model.Category;
import com.huerto_hogar.huerto.hogar.model.Product;
import com.huerto_hogar.huerto.hogar.repository.CategoryRepository;
import com.huerto_hogar.huerto.hogar.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public List<CategoryResponse> getAllCategories() {
        return categoryRepository.findAll().stream()
                .map(category -> CategoryResponse.builder()
                        .slug(category.getSlug())
                        .name(category.getName())
                        .description(category.getDescription())
                        .image(category.getImage())
                        .products(null) // No incluir productos en listado
                        .build())
                .collect(Collectors.toList());
    }

    public CategoryResponse getCategoryBySlug(String slug) {
        Category category = categoryRepository.findById(slug)
                .orElseThrow(() -> new NotFoundException("Categoría no encontrada"));

        List<Product> products = productRepository.findByCategory_SlugAndDeletedFalse(slug);
        
        List<ProductResponse> productResponses = products.stream()
                .map(product -> ProductResponse.builder()
                        .id(product.getId())
                        .name(product.getName())
                        .category(product.getCategory().getSlug())
                        .stock(product.getStock())
                        .stockLabel(product.getStockLabel())
                        .price(product.getPrice())
                        .image(product.getImage())
                        .build())
                .collect(Collectors.toList());

        return CategoryResponse.builder()
                .slug(category.getSlug())
                .name(category.getName())
                .description(category.getDescription())
                .image(category.getImage())
                .products(productResponses)
                .build();
    }
}
