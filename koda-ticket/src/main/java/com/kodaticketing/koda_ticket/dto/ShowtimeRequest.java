package com.kodaticketing.koda_ticket.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

public record ShowtimeRequest(
    @NotNull(message = "Movie ID is required")
    Long movieId,

    @NotNull(message = "Studio ID is required")
    Long studioId,

    @NotNull(message = "Start time is required")
    @Future(message = "Start time must be in the future")
    LocalDateTime startTime
) {}
