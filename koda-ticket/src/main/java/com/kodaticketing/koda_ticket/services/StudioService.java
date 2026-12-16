package com.kodaticketing.koda_ticket.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kodaticketing.koda_ticket.Exception.TicketNotFoundException;
import com.kodaticketing.koda_ticket.common.aspect.TrackExecutionTime;
import com.kodaticketing.koda_ticket.dto.StudioRequest;
import com.kodaticketing.koda_ticket.dto.StudioResponse;
import com.kodaticketing.koda_ticket.dto.UpdateRequest;
import com.kodaticketing.koda_ticket.models.Cinema;
import com.kodaticketing.koda_ticket.models.Studio;
import com.kodaticketing.koda_ticket.repositories.CinemaRepository;
import com.kodaticketing.koda_ticket.repositories.StudioRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudioService {
    private final StudioRepository repo;
    private final CinemaRepository cinemaRepository;

    @TrackExecutionTime
    @Transactional(readOnly = true)
    public List<StudioResponse> findAll() {
        return repo.findAll()
                .stream()
                .map(StudioResponse::from)
                .toList();
    }

    @TrackExecutionTime
    @Transactional(readOnly = true)
    public StudioResponse findById(long id) {
        Studio studio = repo.findById(id)
                .orElseThrow(() -> new TicketNotFoundException(id));

        return StudioResponse.from(studio);
    }

    @TrackExecutionTime
    @Transactional
    public StudioResponse create(StudioRequest request) {

        Cinema cinema = cinemaRepository.findById(request.cinemaId())
                .orElseThrow(() -> new TicketNotFoundException(request.cinemaId()));

        Studio studio = Studio.builder()
                .studioName(request.studioName())
                .cinema(cinema)
                .build();

        Studio savedStudio = repo.save(studio);
        return StudioResponse.from(savedStudio);
    }

    @TrackExecutionTime
    @Transactional
    public StudioResponse update(long id, UpdateRequest request) {
        Studio existingStudio = repo.findById(id)
                .orElseThrow(() -> new TicketNotFoundException(id));

        Cinema cinema = cinemaRepository.findById(request.cinemaId())
                .orElseThrow(() -> new TicketNotFoundException(request.cinemaId()));

        existingStudio.update(request.studioName(), cinema);
        return StudioResponse.from(existingStudio);
    }

    @Transactional
    public void delete(long id) {
        Studio existingStudio = repo.findById(id)
                .orElseThrow(() -> new TicketNotFoundException(id));

        repo.delete(existingStudio);
    }
}
