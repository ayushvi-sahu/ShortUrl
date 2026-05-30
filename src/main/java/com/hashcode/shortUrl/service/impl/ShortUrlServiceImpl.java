package com.hashcode.shortUrl.service.impl;

import com.hashcode.shortUrl.model.ShortUrl;
import com.hashcode.shortUrl.repository.ShortUrlMongoRepository;
import com.hashcode.shortUrl.service.ShortUrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class ShortUrlServiceImpl implements ShortUrlService {

    @Autowired
    private ShortUrlMongoRepository repository;

    @Override
    public ShortUrl createShortUrl(String originalUrl) {

        ShortUrl url = new ShortUrl();
        url.setOriginalUrl(originalUrl);
        url.setShortCode(generateShortCode());

        return repository.save(url);
    }

    @Override
    public String getOriginalUrl(String shortCode) {

        ShortUrl url = repository.findByShortCode(shortCode).orElseThrow(() -> new RuntimeException("URL not found"));
        url.setClickCount(url.getClickCount() + 1);
        repository.save(url);

        return url.getOriginalUrl();
    }

    private String generateShortCode() {

        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        Random random = new Random();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 6; i++) {
            sb.append(characters.charAt(random.nextInt(characters.length())));
        }

        return sb.toString();
    }
}