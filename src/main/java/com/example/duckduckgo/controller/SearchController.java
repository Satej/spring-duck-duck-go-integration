package com.example.duckduckgo.controller;

import com.example.duckduckgo.dto.SearchResponse;
import com.example.duckduckgo.service.DuckDuckGoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/search")
public class SearchController {
    private final DuckDuckGoService duckDuckGoService;

    @Autowired
    public SearchController(DuckDuckGoService duckDuckGoService) {
        this.duckDuckGoService = duckDuckGoService;
    }

    @GetMapping
    public ResponseEntity<SearchResponse> search(@RequestParam(name = "q", required = true) String query) {
        SearchResponse response = duckDuckGoService.search(query);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/images")
    public ResponseEntity<SearchResponse> images(@RequestParam(name = "q", required = true) String query) {
        SearchResponse response = duckDuckGoService.images(query);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/news")
    public ResponseEntity<SearchResponse> news(@RequestParam(name = "q", required = true) String query) {
        SearchResponse response = duckDuckGoService.news(query);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/videos")
    public ResponseEntity<SearchResponse> videos(@RequestParam(name = "q", required = true) String query) {
        SearchResponse response = duckDuckGoService.videos(query);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/books")
    public ResponseEntity<SearchResponse> books(@RequestParam(name = "q", required = true) String query) {
        SearchResponse response = duckDuckGoService.books(query);
        return ResponseEntity.ok(response);
    }
}
