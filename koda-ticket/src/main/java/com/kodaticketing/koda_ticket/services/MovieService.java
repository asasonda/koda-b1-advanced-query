package com.kodaticketing.koda_ticket.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kodaticketing.koda_ticket.Exception.TicketNotFoundException;
import com.kodaticketing.koda_ticket.common.aspect.TrackExecutionTime;
import com.kodaticketing.koda_ticket.dto.MovieRequest;
import com.kodaticketing.koda_ticket.dto.MovieResponse;
import com.kodaticketing.koda_ticket.models.Movie;
import com.kodaticketing.koda_ticket.repositories.MovieRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepository repo;

    @TrackExecutionTime
    @Transactional(readOnly = true)
    public List<MovieResponse> getAll() {
        return repo.findAll()
                .stream()
                .map(MovieResponse::from)
                .toList();
    }

    @TrackExecutionTime
    @Transactional(readOnly = true)
    public MovieResponse findById(Long id) {
        Movie movie = repo.findById(id)
                .orElseThrow(() -> new TicketNotFoundException(id));

        return MovieResponse.from(movie);
    }

    @TrackExecutionTime
    @Transactional
    public MovieResponse create(MovieRequest request) {
        Movie movie = Movie.builder()
                .title(request.title())
                .durationMinutes(request.durationMinutes())
                .build();

        Movie saved = repo.save(movie);
        return MovieResponse.from(saved);
    }

    @TrackExecutionTime
    @Transactional
    public MovieResponse update(Long id, MovieRequest request) {
        Movie existingMovie = repo.findById(id)
                .orElseThrow(() -> new TicketNotFoundException(id));

        existingMovie.update(
                request.title(),
                request.durationMinutes()
        );
        return MovieResponse.from(existingMovie);
    }

    @TrackExecutionTime
    @Transactional
    public void delete(Long id) {
        Movie existingMovie = repo.findById(id)
                .orElseThrow(() -> new TicketNotFoundException(id));

        repo.delete(existingMovie);
    }
}
