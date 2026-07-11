package com.aditya.urlshortener.service;

public interface UrlShortenerService {

    String createShortUrl(String originalUrl);

    String getOriginalUrl(String shortCode);
}
