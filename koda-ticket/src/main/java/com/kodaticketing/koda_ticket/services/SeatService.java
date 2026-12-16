package com.kodaticketing.koda_ticket.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kodaticketing.koda_ticket.Exception.TicketNotFoundException;
import com.kodaticketing.koda_ticket.common.aspect.TrackExecutionTime;
import com.kodaticketing.koda_ticket.dto.SeatRequest;
import com.kodaticketing.koda_ticket.dto.SeatResponse;
import com.kodaticketing.koda_ticket.models.Seat;
import com.kodaticketing.koda_ticket.models.Studio;
import com.kodaticketing.koda_ticket.repositories.SeatRepository;
import com.kodaticketing.koda_ticket.repositories.StudioRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SeatService {
    private final SeatRepository repo;
    private final StudioRepository studioRepository; 

    @TrackExecutionTime
    @Transactional(readOnly = true)
    public List<SeatResponse> getAll() {
        return repo.findAll()
                .stream()
                .map(SeatResponse::from)
                .toList();
    }

    @TrackExecutionTime
    @Transactional(readOnly = true)
    public SeatResponse findById(Long id) {
        Seat seat = repo.findById(id)
                .orElseThrow(() -> new TicketNotFoundException(id));

        return SeatResponse.from(seat);
    }

    @TrackExecutionTime
    @Transactional
    public SeatResponse create(SeatRequest request) {
        Studio studio = studioRepository.findById(request.studioId())
                .orElseThrow(() -> new TicketNotFoundException(request.studioId()));

        Seat seat = Seat.builder()
                .seatName(request.seatName())
                .studio(studio)
                .build();

        Seat savedSeat = repo.save(seat);
        return SeatResponse.from(savedSeat);
    }

    @TrackExecutionTime
    @Transactional
    public SeatResponse update(Long id, SeatRequest request) {
        Seat existingSeat = repo.findById(id)
                .orElseThrow(() -> new TicketNotFoundException(id));

        Studio studio = studioRepository.findById(request.studioId())
                .orElseThrow(() -> new TicketNotFoundException(request.studioId()));

        existingSeat.update(request.seatName(), studio);
        return SeatResponse.from(existingSeat);
    }

    @TrackExecutionTime
    @Transactional
    public void delete(Long id) {
        Seat existingSeat = repo.findById(id)
                .orElseThrow(() -> new TicketNotFoundException(id));

        repo.delete(existingSeat);
    }


}
