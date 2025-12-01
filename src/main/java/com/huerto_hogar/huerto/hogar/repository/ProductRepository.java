package com.huerto_hogar.huerto.hogar.repository;

import com.huerto_hogar.huerto.hogar.model.Category;
import com.huerto_hogar.huerto.hogar.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, String> {
    
    List<Product> findByDeletedFalse();
    
    Optional<Product> findByIdAndDeletedFalse(String id);
    
    List<Product> findByCategoryAndDeletedFalse(Category category);
    
    List<Product> findByCategory_SlugAndDeletedFalse(String categorySlug);
    
    @Query("SELECT p FROM Product p WHERE p.deleted = false AND LOWER(p.name) LIKE LOWER(CONCAT('%', :search, '%'))")
    List<Product> searchByName(@Param("search") String search);
    
    @Query("SELECT p FROM Product p WHERE p.deleted = false AND p.category.slug = :categorySlug AND LOWER(p.name) LIKE LOWER(CONCAT('%', :search, '%'))")
    List<Product> searchByCategoryAndName(@Param("categorySlug") String categorySlug, @Param("search") String search);
    
    List<Product> findByDeletedTrue();
}
