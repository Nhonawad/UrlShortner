package com.example.urlShortner.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "url_mapping")
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class UrlMapping {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;

    @Column(name = "short_code",unique = true,nullable = false)
    private String shortCode;

    @Column(name = "original_url",nullable = false)
    private String originalUrl;

    @Column(name = "create_date",nullable = false)
    private LocalDate createDate;

    @Column(name="is_deleted",nullable = false)
    private Boolean isDeleted;
}
