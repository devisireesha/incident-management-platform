package com.company.incident.search.presentation.controller;

import com.company.incident.search.application.dto.response.SearchResponse;
import com.company.incident.search.application.service.SearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/search")
@RequiredArgsConstructor
public class SearchController {

    private final SearchService searchService;

    @GetMapping("/incidents")
    public List<SearchResponse> search(
            @RequestParam String q
    ) {
        return searchService.search(q);
    }
}