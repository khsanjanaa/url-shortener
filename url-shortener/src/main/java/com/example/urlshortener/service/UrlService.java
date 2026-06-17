package com.example.urlshortener.service;

import com.example.urlshortener.dto.UrlRequest;
import com.example.urlshortener.dto.UrlResponse;
import com.example.urlshortener.entity.Url;
import com.example.urlshortener.repository.UrlRepository;
import com.example.urlshortener.dto.AnalyticsResponse;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class UrlService {

    private UrlRepository urlRepository;

    private static final String BASE_URL = "http://localhost:9999/";

    public UrlService(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }

    public UrlResponse shortenUrl(UrlRequest request) {

    	String shortCode;

    	if (request.getCustomAlias() != null &&
    	    !request.getCustomAlias().isBlank()) {

    	    if (urlRepository.existsByShortCode(request.getCustomAlias())) {
    	        throw new RuntimeException("Alias already exists");
    	    }

    	    shortCode = request.getCustomAlias();
    	} else {
    	    shortCode = generateShortCode();
    	}

        Url url = new Url();
        url.setLongUrl(request.getLongUrl());
        url.setShortCode(shortCode);
        url.setClickCount(0);
        url.setCreatedAt(LocalDateTime.now());
        url.setExpiryTime(LocalDateTime.now().plusDays(1));

        urlRepository.save(url);

        return new UrlResponse(BASE_URL + shortCode);
    }

    public String getLongUrl(String shortCode) {

        Url url = urlRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new RuntimeException("Short URL not found"));
        if (url.getExpiryTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Link Expired");
        }

        url.setClickCount(url.getClickCount() + 1);

        urlRepository.save(url);

        return url.getLongUrl();
    }

    private String generateShortCode() {

        String chars =
                "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

        Random random = new Random();

        StringBuilder code = new StringBuilder();

        for (int i = 0; i < 6; i++) {
            code.append(chars.charAt(random.nextInt(chars.length())));
        }

        if (urlRepository.existsByShortCode(code.toString())) {
            return generateShortCode();
        }

        return code.toString();
    }
    public AnalyticsResponse getAnalytics(String shortCode) {

        Url url = urlRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new RuntimeException("Short URL not found"));

        return new AnalyticsResponse(
                url.getShortCode(),
                url.getLongUrl(),
                url.getClickCount(),
                url.getCreatedAt()
        );
    }
}