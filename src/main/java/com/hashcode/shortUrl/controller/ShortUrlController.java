package com.hashcode.shortUrl.controller;

import com.hashcode.shortUrl.model.ShortUrl;
import com.hashcode.shortUrl.service.ShortUrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api")
public class ShortUrlController {

    @Autowired
    private ShortUrlService service;

    @PostMapping("/shorten")
    public ShortUrl shortenUrl(@RequestBody Map<String, String> request) {

        String originalUrl = request.get("url");
        return service.createShortUrl(originalUrl);
    }

    @GetMapping("/{shortCode}")
    public void redirect(@PathVariable String shortCode, HttpServletResponse response) throws Exception {

        String originalUrl = service.getOriginalUrl(shortCode);
        response.sendRedirect (originalUrl);
    }
}