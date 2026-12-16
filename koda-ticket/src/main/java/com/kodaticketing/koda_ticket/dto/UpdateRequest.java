package com.kodaticketing.koda_ticket.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UpdateRequest(
    @NotBlank(message = "Studio name is required")
    String studioName,

    @NotNull(message = "Cinema ID is required")
    Long cinemaId
) {}
