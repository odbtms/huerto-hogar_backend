package com.huerto_hogar.huerto.hogar.service;

import com.huerto_hogar.huerto.hogar.dto.product.ProductHistoryResponse;
import com.huerto_hogar.huerto.hogar.dto.product.ProductRequest;
import com.huerto_hogar.huerto.hogar.dto.product.ProductResponse;
import com.huerto_hogar.huerto.hogar.dto.product.ProductUpdateRequest;
import com.huerto_hogar.huerto.hogar.exception.NotFoundException;
import com.huerto_hogar.huerto.hogar.model.Category;
import com.huerto_hogar.huerto.hogar.model.Product;
import com.huerto_hogar.huerto.hogar.repository.CategoryRepository;
import com.huerto_hogar.huerto.hogar.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public List<ProductResponse> getAllProducts(String category, String search) {
        List<Product> products;

        if (category != null && search != null) {
            products = productRepository.searchByCategoryAndName(category, search);
        } else if (category != null) {
            products = productRepository.findByCategory_SlugAndDeletedFalse(category);
        } else if (search != null) {
            products = productRepository.searchByName(search);
        } else {
            products = productRepository.findByDeletedFalse();
        }

        return products.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public ProductResponse getProductById(String id) {
        Product product = productRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Producto no encontrado"));
        return toResponse(product);
    }

    @Transactional
    public ProductResponse createProduct(ProductRequest request) {
        // Buscar la categoría por slug
        Category category = categoryRepository.findById(request.getCategory())
                .orElseThrow(() -> new NotFoundException("Categoría no encontrada: " + request.getCategory()));
        
        // Generar ID automáticamente si no se proporciona
        String productId = request.getId();
        if (productId == null || productId.isBlank()) {
            productId = UUID.randomUUID().toString();
        }
        
        Product product = Product.builder()
                .id(productId)
                .name(request.getName())
                .category(category)
                .stock(request.getStock())
                .stockLabel(request.getStockLabel())
                .price(request.getPrice())
                .description(request.getDescription())
                .image(request.getImage())
                .deleted(false)
                .build();

        productRepository.save(product);
        return toResponse(product);
    }

    @Transactional
    public ProductResponse updateProduct(String id, ProductUpdateRequest request) {
        Product product = productRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Producto no encontrado"));
        
        Category category = categoryRepository.findById(request.getCategory())
                .orElseThrow(() -> new NotFoundException("Categoría no encontrada: " + request.getCategory()));

        product.setName(request.getName());
        product.setCategory(category);
        product.setStock(request.getStock());
        product.setStockLabel(request.getStockLabel());
        product.setPrice(request.getPrice());
        product.setDescription(request.getDescription());
        product.setImage(request.getImage());

        productRepository.save(product);
        return toResponse(product);
    }

    @Transactional
    public void deleteProduct(String id) {
        Product product = productRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Producto no encontrado"));

        product.setDeleted(true);
        product.setDeletedAt(LocalDateTime.now());
        productRepository.save(product);
    }

    public List<ProductHistoryResponse> getDeletedProducts() {
        return productRepository.findByDeletedTrue().stream()
                .map(product -> ProductHistoryResponse.builder()
                        .id(product.getId())
                        .name(product.getName())
                        .category(product.getCategory().getName())
                        .deletedAt(product.getDeletedAt())
                        .build())
                .collect(Collectors.toList());
    }

    private ProductResponse toResponse(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .category(product.getCategory().getSlug())
                .stock(product.getStock())
                .stockLabel(product.getStockLabel())
                .price(product.getPrice())
                .description(product.getDescription())
                .image(product.getImage())
                .build();
    }
}
