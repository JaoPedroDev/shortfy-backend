package com.jaopedrodev.shortfy.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jaopedrodev.shortfy.models.Url;

public interface UrlRepository extends JpaRepository<Url, Integer> {

    Optional<Url> findByShortUrl(String shortUrl);

    Optional<Url> findByFullUrl(String fullUrl);
}
