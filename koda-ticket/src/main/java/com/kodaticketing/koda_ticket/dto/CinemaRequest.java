package com.kodaticketing.koda_ticket.dto;

import jakarta.validation.constraints.NotBlank;

public record CinemaRequest(
    @NotBlank(message = "Cinema name is required")
    String name
) {}
