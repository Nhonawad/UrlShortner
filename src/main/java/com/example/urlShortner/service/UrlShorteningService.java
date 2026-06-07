package com.example.urlShortner.service;

import com.example.urlShortner.dto.UrlShortResponse;
import com.example.urlShortner.entity.UrlMapping;
import com.example.urlShortner.repository.UrlMappingRepository;
import org.springframework.cache.annotation.Cacheable;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CachePut;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.sql.SQLOutput;
import java.time.LocalDate;
import java.util.Optional;


@Service
@Data
public class UrlShorteningService {
    private final UrlMappingRepository urlMapRepo;


    public UrlShorteningService(UrlMappingRepository urlMapRepo) {
        this.urlMapRepo = urlMapRepo;
    }

    private static final String urlCharacters = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int shortCodeLength = 6;
    private final SecureRandom random = new SecureRandom();

    public UrlShortResponse createShortUrl(String originalUrl,String baseUrl){
        String shortcode = generateUniqueShortCode();
        UrlMapping saved = saveUrlMapping(shortcode,originalUrl);
        return new UrlShortResponse(saved.getOriginalUrl(),saved.getShortCode(),baseUrl + "/" + saved.getShortCode());
    }

    @Cacheable(value = "urlCache", key = "#shortCode", unless = "#result == null")
    public String getOriginalUrl(String shortCode) {
        Optional<UrlMapping> mapping = urlMapRepo.findByShortCode(shortCode);

        return mapping.map(UrlMapping::getOriginalUrl).orElse(null);
    }

    @CachePut(value = "urlCache", key = "#shortCode")
    public String saveInCache(String shortCode, String originalUrl,LocalDate createDate,Boolean isDelated) {
        return originalUrl;
    }

    public UrlMapping saveUrlMapping(String shortCode,String originalUrl){
        UrlMapping urlMapping = UrlMapping.builder().shortCode(shortCode).originalUrl(originalUrl).createDate(LocalDate.now()).isDeleted(Boolean.FALSE).build();
        UrlMapping saved = urlMapRepo.save(urlMapping);
        saveInCache(saved.getShortCode(),saved.getOriginalUrl(),saved.getCreateDate(),saved.getIsDeleted());
        return saved;
    }
    private String generateUniqueShortCode(){
        String shortCode;
        do{
            shortCode = generateRandomCode();
        }while(urlMapRepo.findByShortCode(shortCode).isPresent());
        return shortCode;
    }
    private String generateRandomCode(){
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<shortCodeLength;i++){
            int index = random.nextInt(urlCharacters.length());
            sb.append(urlCharacters.charAt(index));
        }
        return sb.toString();
    }

}
