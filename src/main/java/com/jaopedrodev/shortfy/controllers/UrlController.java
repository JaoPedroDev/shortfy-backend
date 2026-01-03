package com.jaopedrodev.shortfy.controllers;

import java.net.URI;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jaopedrodev.shortfy.dtos.FullUrlDto;
import com.jaopedrodev.shortfy.dtos.ShortUrlDto;
import com.jaopedrodev.shortfy.services.UrlService;

import jakarta.servlet.http.HttpServletResponse;

@RestController
public class UrlController {

    private final UrlService urlService;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    @PostMapping("/saveUrl")
    public ShortUrlDto saveUrl(@RequestBody FullUrlDto fullUrlDto) {
        return urlService.saveUrl(fullUrlDto);
    }

    @GetMapping("/getShortUrl")
    public ShortUrlDto getShortUrl(@RequestBody ShortUrlDto shortUrlDto) {
        return urlService.getShortUrl(shortUrlDto);
    }

    // GetFullUrl
    // @GetMapping("/api/getFullUrl")
    // public FullUrlDto getFullUrl(@RequestBody FullUrlDto fullUrlDto) {
    // return urlService.getFullUrl(fullUrlDto);
    // }

    @GetMapping("/{shortUrl}")
    public ResponseEntity<Void> redirect(@PathVariable String shortUrl) {
        return urlService.redirectToUrl(shortUrl);
    }

}
