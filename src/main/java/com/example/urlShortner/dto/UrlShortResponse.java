package com.example.urlShortner.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UrlShortResponse {
    private String originalUrl;
    private String shortCode;
    private String shortUrl;
}
