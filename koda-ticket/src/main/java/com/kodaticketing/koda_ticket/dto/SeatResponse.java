package com.kodaticketing.koda_ticket.dto;

import com.kodaticketing.koda_ticket.models.Seat;

public record SeatResponse(
    Long id,
    String seatName,
    Long studioId,
    String studioName
) {
    public static SeatResponse from(Seat seat) {
        return new SeatResponse(
            seat.getId(),
            seat.getSeatName(),
            seat.getStudio().getId(),
            seat.getStudio().getStudioName()
        );
    }
}
