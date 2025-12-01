package com.huerto_hogar.huerto.hogar.service;

import com.huerto_hogar.huerto.hogar.dto.review.ReviewRequest;
import com.huerto_hogar.huerto.hogar.dto.review.ReviewResponse;
import com.huerto_hogar.huerto.hogar.exception.ForbiddenException;
import com.huerto_hogar.huerto.hogar.exception.NotFoundException;
import com.huerto_hogar.huerto.hogar.model.Product;
import com.huerto_hogar.huerto.hogar.model.Review;
import com.huerto_hogar.huerto.hogar.model.User;
import com.huerto_hogar.huerto.hogar.repository.ProductRepository;
import com.huerto_hogar.huerto.hogar.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;

    public List<ReviewResponse> getReviewsByProductId(String productId) {
        List<Review> reviews = reviewRepository.findByProductId(productId);
        return reviews.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public ReviewResponse createReview(String productId, ReviewRequest request, User user) {
        Product product = productRepository.findByIdAndDeletedFalse(productId)
                .orElseThrow(() -> new NotFoundException("Producto no encontrado"));

        Review review = Review.builder()
                .product(product)
                .user(user)
                .rating(request.getRating())
                .comment(request.getComment())
                .createdAt(LocalDateTime.now())
                .build();

        reviewRepository.save(review);
        return toResponse(review);
    }

    @Transactional
    public void deleteReview(String productId, UUID reviewId, User user) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new NotFoundException("Reseña no encontrada"));

        if (!review.getProduct().getId().equals(productId)) {
            throw new NotFoundException("Reseña no encontrada para este producto");
        }

        // Verificar si es el autor o admin
        if (!review.getUser().getId().equals(user.getId()) && !user.getIsAdmin()) {
            throw new ForbiddenException("No tienes permiso para eliminar esta reseña");
        }

        reviewRepository.delete(review);
    }

    private ReviewResponse toResponse(Review review) {
        return ReviewResponse.builder()
                .id(review.getId())
                .productId(review.getProduct().getId())
                .userId(review.getUser().getId())
                .authorName(review.getUser().getFullName())
                .rating(review.getRating())
                .comment(review.getComment())
                .createdAt(review.getCreatedAt())
                .build();
    }
}
