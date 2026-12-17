package com.kodaticketing.koda_ticket.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record MovieRequest(
    @NotBlank(message = "Movie title is required")
    String title,

    @Positive(message = "Duration must be greater than zero")
    int durationMinutes
){}