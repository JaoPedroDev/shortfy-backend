package com.jaopedrodev.shortfy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.jaopedrodev.shortfy.services.UrlService;

@SpringBootApplication
public class ShortfyApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShortfyApplication.class, args);

        UrlService.generateRandomString();
    }

}
