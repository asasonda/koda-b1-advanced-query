package com.kodaticketing.koda_ticket.dto;

import com.kodaticketing.koda_ticket.models.Movie;

public record MovieResponse(
    Long id,
    String title,
    int durationMinutes
) {
    public static MovieResponse from(Movie movie) {
        return new MovieResponse(
            movie.getId(),
            movie.getTitle(),
            movie.getDurationMinutes()
        );
    }
}