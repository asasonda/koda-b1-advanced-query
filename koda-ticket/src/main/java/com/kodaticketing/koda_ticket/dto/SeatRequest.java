package com.kodaticketing.koda_ticket.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SeatRequest(
    @NotBlank(message = "Seat name is required")
    String seatName,

    @NotNull(message = "Studio ID is required")
    Long studioId
) {}
