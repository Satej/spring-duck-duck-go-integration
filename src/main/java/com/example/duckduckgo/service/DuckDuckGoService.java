package com.example.duckduckgo.service;

import com.example.duckduckgo.dto.SearchResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class DuckDuckGoService {
    private static final String DDG_API_URL = "https://api.duckduckgo.com/";
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    public DuckDuckGoService() {
        this.restTemplate = new RestTemplate();
        this.objectMapper = new ObjectMapper();
        this.restTemplate.setInterceptors(java.util.Collections.singletonList(
            (request, body, execution) -> {
                request.getHeaders().set("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36");
                return execution.execute(request, body);
            }
        ));
    }

    public SearchResponse search(String query) {
        return performSearch(query, null);
    }

    public SearchResponse images(String query) {
        return performSearch(query, "images");
    }

    public SearchResponse news(String query) {
        return performSearch(query, "news");
    }

    public SearchResponse videos(String query) {
        return performSearch(query, "videos");
    }

    public SearchResponse books(String query) {
        return performSearch(query, "books");
    }

    private SearchResponse performSearch(String query, String searchType) {
        StringBuilder urlBuilder = new StringBuilder(DDG_API_URL);
        urlBuilder.append("?q={query}&format=json");
        if (searchType != null) {
            urlBuilder.append("&ia=").append(searchType);
        }

        try {
            String responseJson = restTemplate.getForObject(urlBuilder.toString(), String.class, query);
            SearchResponse response = objectMapper.readValue(responseJson, SearchResponse.class);
            return response;
        } catch (Exception e) {
            throw new RuntimeException("Failed to search DuckDuckGo: " + e.getMessage(), e);
        }
    }
}
