package com.learning.tools;

import com.learning.domain.VideoSearchResponse;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class SearchTools {

    private final RestClient restClient;

    @Value("${serpapi.api-key}")
    private String apiKey;

    public SearchTools(@Value("${serpapi.base-url}") String baseUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    @McpTool(description = "Search YouTube videos using a search query and return the results", name = "search_youtube")
    public VideoSearchResponse searchYouTube(String searchQuery) {
        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .queryParam("engine", "youtube")
                        .queryParam("search_query", searchQuery)
                        .queryParam("api_key", apiKey)
                        .build())
                .retrieve()
                .body(VideoSearchResponse.class);
    }
}
