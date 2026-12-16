package com.kodaticketing.koda_ticket.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kodaticketing.koda_ticket.Exception.TicketNotFoundException;
import com.kodaticketing.koda_ticket.common.aspect.TrackExecutionTime;
import com.kodaticketing.koda_ticket.dto.CinemaRequest;
import com.kodaticketing.koda_ticket.dto.CinemaResponse;
import com.kodaticketing.koda_ticket.models.Cinema;
import com.kodaticketing.koda_ticket.repositories.CinemaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CinemaService {
    private final CinemaRepository repo;

    @TrackExecutionTime
    @Transactional(readOnly = true)
    public List<CinemaResponse> getAll() {
        return repo.findAll()
                .stream()
                .map(CinemaResponse::from)
                .toList();
    }

    @TrackExecutionTime
    @Transactional(readOnly = true)
    public CinemaResponse findById(long id) {
        Cinema cinema = repo.findById(id)
                .orElseThrow(() -> new TicketNotFoundException(id));

        return CinemaResponse.from(cinema);
    }

    @TrackExecutionTime
    @Transactional
    public CinemaResponse create(CinemaRequest request) {
        Cinema cinema = Cinema.builder()
                .name(request.name())
                .build();

        Cinema saved = repo.save(cinema);
        return CinemaResponse.from(saved);
    }

    @Transactional
    public CinemaResponse update(long id, CinemaRequest request) {
        Cinema existingCinema = repo.findById(id)
                .orElseThrow(() -> new TicketNotFoundException(id));

        existingCinema.updateName(request.name());

        return CinemaResponse.from(existingCinema);
    }

    @TrackExecutionTime
    @Transactional
    public void delete(long id) {
        Cinema existingCinema = repo.findById(id)
                .orElseThrow(() -> new TicketNotFoundException(id));

        repo.delete(existingCinema);
    }
}
