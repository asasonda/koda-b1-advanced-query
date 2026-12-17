package com.kodaticketing.koda_ticket.dto;

import java.time.LocalDateTime;

import com.kodaticketing.koda_ticket.models.Showtime;

public record ShowtimeResponse(
    Long id,
    Long movieId,
    String movieTitle,
    Long studioId,
    String studioName,
    LocalDateTime startTime,
    LocalDateTime endTime
) {
    public static ShowtimeResponse from(Showtime showtime) {
        return new ShowtimeResponse(
            showtime.getId(),
            showtime.getMovie().getId(),
            showtime.getMovie().getTitle(),
            showtime.getStudio().getId(),
            showtime.getStudio().getStudioName(),
            showtime.getStartTime(),
            showtime.getEndTime()
        );
    }
}