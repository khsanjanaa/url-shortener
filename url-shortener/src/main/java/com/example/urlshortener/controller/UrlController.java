package com.example.urlshortener.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.urlshortener.dto.AnalyticsResponse;

import com.example.urlshortener.dto.UrlRequest;
import com.example.urlshortener.dto.UrlResponse;
import com.example.urlshortener.service.UrlService;

@RestController
public class UrlController {

    private UrlService urlService;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    @PostMapping("/api/urls")
    public UrlResponse shortenUrl(@RequestBody UrlRequest request) {
        return urlService.shortenUrl(request);
    }

    @GetMapping("/api/test-create")
    public UrlResponse testCreate() {
        UrlRequest request = new UrlRequest();
        request.setLongUrl("https://www.google.com");
        return urlService.shortenUrl(request);
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirect(@PathVariable String shortCode) {
        String longUrl = urlService.getLongUrl(shortCode);

        return ResponseEntity
                .status(302)
                .header(HttpHeaders.LOCATION, longUrl)
                .build();
    }
    @GetMapping("/api/analytics/{shortCode}")
    public AnalyticsResponse getAnalytics(@PathVariable String shortCode) {
        return urlService.getAnalytics(shortCode);
    }
    @GetMapping("/api/test-alias")
    public UrlResponse testAlias() {

        UrlRequest request = new UrlRequest();

        request.setLongUrl("https://github.com");

        request.setCustomAlias("sanjana");

        return urlService.shortenUrl(request);
    }
    @GetMapping("/api/test-expiry")
    public String testExpiry() {

        return "Expiry feature enabled";
    }
}