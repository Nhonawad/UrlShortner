package com.example.urlShortner.repository;

import com.example.urlShortner.entity.UrlMapping;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UrlMappingRepository extends JpaRepository<UrlMapping,Long> {


    public Optional<UrlMapping> findByShortCode(String shortCode);
}
