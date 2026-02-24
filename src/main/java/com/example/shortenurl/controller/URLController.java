package com.example.shortenurl.controller;

import com.example.shortenurl.dto.RequestURLDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.shortenurl.service.URLService;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.view.RedirectView;

@Getter
@RestController
@AllArgsConstructor
@RequestMapping("/api/urls")
public class URLController {

    URLService urlService;

    @PostMapping("/shorten")
    public ResponseEntity<String> shortenURL(@RequestBody RequestURLDto requestURLDto) {

        String shortenURL = urlService.shortenURL(requestURLDto.getOriginalUrl());

        return  new ResponseEntity<>(shortenURL, HttpStatus.CREATED);
    }

    @GetMapping("/{shortURL}")
    public RedirectView redirectToOriginal(@PathVariable String shortURL) {
        String originalURL = urlService.redirectToOriginalURL(shortURL);
        return new RedirectView(originalURL) ; // 302 redirect
    }
}
