package com.huerto_hogar.huerto.hogar.dto.review;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReviewResponse {
    private UUID id;
    private String productId;
    private UUID userId;
    private String authorName;
    private Integer rating;
    private String comment;
    private LocalDateTime createdAt;
}
