package com.example.shortenurl.repository;

import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class URLRepository {

    private Map<String, String> urls = new HashMap<>();



        public void saveURLMapping( String shortURL,String originalURL ) {
            this.urls.put(shortURL, originalURL);
        }

        public boolean existsByShortURL(String shortURL) {

            return urls.containsKey(shortURL);
        }

        public String findOriginalURL(String shortURL) {

            return urls.get(shortURL);
        }
}
