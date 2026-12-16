package com.kodaticketing.koda_ticket.dto;

import com.kodaticketing.koda_ticket.models.Studio;

public record StudioResponse(
    Long id,
    String studioName,
    Long cinemaId,
    String cinemaName
) {
    public static StudioResponse from(Studio studio) {
        return new StudioResponse(
            studio.getId(),
            studio.getStudioName(),
            studio.getCinema().getId(),
            studio.getCinema().getName()
        );
    }
}
