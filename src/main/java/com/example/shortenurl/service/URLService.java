package com.example.shortenurl.service;

import org.springframework.stereotype.Service;

public interface URLService {
    String shortenURL(String originalURL);
    String redirectToOriginalURL(String shortURL);
}
