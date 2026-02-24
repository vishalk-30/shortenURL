package com.example.shortenurl.service;

import com.example.shortenurl.repository.URLRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class URLServiceImpl implements URLService {

    String characters = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    URLRepository urlRepository;

    public URLServiceImpl(URLRepository urlRepository) {
        this.urlRepository = urlRepository;
    }



    @Override
    public String shortenURL(String originalURL) {
        StringBuilder hashValue = new StringBuilder();
        StringBuilder shortendUrl = new StringBuilder("http://localhost:8080/api/urls/");
        for (int i = 0; i < 8; i++) {
            int index = (int) (Math.random() * characters.length());
            hashValue.append(characters.charAt(index));
        }
        if(urlRepository.existsByShortURL(hashValue.toString())) {;
            return shortenURL(originalURL);
        }

        urlRepository.saveURLMapping(hashValue.toString(), originalURL);
        shortendUrl.append(hashValue);

        return shortendUrl.toString();
    }

    @Override
    public String redirectToOriginalURL(String shortURL) {
        return urlRepository.findOriginalURL(shortURL);
    }
}
