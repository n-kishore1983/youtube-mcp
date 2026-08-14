package com.learning.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Top-level wrapper record for the response payload.
 */
public record VideoSearchResponse(
        @JsonProperty("video_results") List<VideoResult> videoResults
) {
    /**
     * Represents an individual video item in the search results.
     */
    public record VideoResult(
            @JsonProperty("position_on_page") Integer positionOnPage,
            String title,
            String link,
            String description,
            Thumbnail thumbnail
    ) {}

    /**
     * Represents the thumbnail URLs associated with a video.
     */
    public record Thumbnail(
            String staticUrl // Mapped to JSON key "static" using Jackson annotation below
    ) {
        public Thumbnail(@JsonProperty("static") String staticUrl) {
            this.staticUrl = staticUrl;
        }
    }
}