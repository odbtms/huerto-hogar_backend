package com.huerto_hogar.huerto.hogar.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "categories")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Category {

    @Id
    private String slug;

    @Column(nullable = false)
    private String name;

    private String description;

    private String image;
}
