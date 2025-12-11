package com.jaopedrodev.shortfy.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jaopedrodev.shortfy.dtos.FullUrlDto;
import com.jaopedrodev.shortfy.dtos.ShortUrlDto;
import com.jaopedrodev.shortfy.services.UrlService;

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
}
