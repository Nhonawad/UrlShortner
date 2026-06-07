package com.example.urlShortner.controller;

import com.example.urlShortner.dto.UrlShortRequest;
import com.example.urlShortner.dto.UrlShortResponse;
import com.example.urlShortner.service.UrlShorteningService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping
public class UrlMappingController {
    private final UrlShorteningService urlShorteningService;

    @PostMapping("/api/short")
    public ResponseEntity<UrlShortResponse> shortUrl(
        @RequestBody UrlShortRequest request, HttpServletRequest httpServletRequest){

        String baseUrl = httpServletRequest.getScheme() + "://" +
                httpServletRequest.getServerName() + ":" +
                httpServletRequest.getServerPort();

        UrlShortResponse response =
                urlShorteningService.createShortUrl(request.getOriginalUrl(), baseUrl);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirectToOriginalUrl(@PathVariable String shortCode) {

        String originalUrl = urlShorteningService.getOriginalUrl(shortCode);

        if (originalUrl == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.status(302)
                .header("Location", originalUrl)
                .build();
    }
}

