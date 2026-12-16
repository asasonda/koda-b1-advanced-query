package com.kodaticketing.koda_ticket.dto;

import com.kodaticketing.koda_ticket.models.Cinema;

public record CinemaResponse(
    Long id,
    String name
) {
    public static CinemaResponse from(Cinema cinema) {
        return new CinemaResponse(
            cinema.getId(),
            cinema.getName()
        );
    }
}
