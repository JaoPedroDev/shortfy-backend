package com.jaopedrodev.shortfy.mappers;

import com.jaopedrodev.shortfy.dtos.FullUrlDto;
import com.jaopedrodev.shortfy.dtos.ShortUrlDto;
import com.jaopedrodev.shortfy.models.Url;
import org.springframework.stereotype.Service;

@Service
public class UrlMapper {

    public FullUrlDto toFullUrlDto(Url url) {
        return new FullUrlDto(url.getFullUrl());
    }

    public ShortUrlDto toShortUrlDto(Url url) {
        return new ShortUrlDto(url.getShortUrl());
    }

    public Url.UrlBuilder toUrlBuilder(FullUrlDto fullUrlDto) {
        return Url.builder()
                .fullUrl(fullUrlDto.fullUrl());
    }

    public Url.UrlBuilder toUrlBuilder(ShortUrlDto shortUrlDto) {
        return Url.builder()
                .shortUrl(shortUrlDto.shortUrl());
    }
}
