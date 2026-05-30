package com.hashcode.shortUrl.service;

import com.hashcode.shortUrl.model.ShortUrl;

public interface ShortUrlService {

    ShortUrl createShortUrl(String originalUrl);

    String getOriginalUrl(String shortCode);
}