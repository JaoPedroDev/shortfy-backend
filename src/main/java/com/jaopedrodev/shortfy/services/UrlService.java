package com.jaopedrodev.shortfy.services;

import java.net.URI;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriComponentsBuilder;

import com.jaopedrodev.shortfy.dtos.FullUrlDto;
import com.jaopedrodev.shortfy.dtos.ShortUrlDto;
import com.jaopedrodev.shortfy.mappers.UrlMapper;
import com.jaopedrodev.shortfy.models.Url;
import com.jaopedrodev.shortfy.repositories.UrlRepository;

@Service
public class UrlService {

    private UrlRepository urlRepository;

    private UrlMapper urlMapper;

    public UrlService(UrlRepository urlRepository, UrlMapper urlMapper) {
        this.urlRepository = urlRepository;
        this.urlMapper = urlMapper;
    }

    public ShortUrlDto saveUrl(FullUrlDto fullUrlDto) {
        var dbUrl = urlRepository.findByFullUrl(fullUrlDto.fullUrl());

        if (dbUrl.isPresent()) {
            return urlMapper.toShortUrlDto(dbUrl.get());
        }

        String generatedShortUrl;

        while (true) {
            generatedShortUrl = generateRandomString();
            if (urlRepository.findByShortUrl(generatedShortUrl).isEmpty()) {
                break;
            }
        }

        Url url = urlMapper.toUrlBuilder(fullUrlDto)
                .shortUrl(generatedShortUrl)
                .build();

        urlRepository.save(url);

        return urlMapper.toShortUrlDto(url);
    }

    public static String generateRandomString() {
        int stringLength = 4;

        int init = 65;
        int last = 115;
        int step = 7;

        StringBuilder stringBuilder = new StringBuilder();

        for (int i = 0; i < stringLength; i++) {
            int randomNumber = init + (int) (Math.random() * ((last - init) + 1));
            stringBuilder.append((char) (randomNumber >= 90 ? randomNumber + step : randomNumber));
        }

        return stringBuilder.toString();
    }

    public ShortUrlDto getShortUrl(ShortUrlDto shortUrlDto) {
        return urlMapper.toShortUrlDto(urlRepository.findByShortUrl(shortUrlDto.shortUrl()).get());
    }

    public FullUrlDto getFullUrl(String shortUrl) {
        return urlMapper.toFullUrlDto(urlRepository.findByShortUrl(shortUrl).get());
    }

    public ResponseEntity<Void> redirectToUrl(String shortUrl) {
        Url url = urlRepository.findByShortUrl(shortUrl).get();

        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create(url.getFullUrl()));

        return new ResponseEntity<>(headers, HttpStatus.FOUND);
    }
}
