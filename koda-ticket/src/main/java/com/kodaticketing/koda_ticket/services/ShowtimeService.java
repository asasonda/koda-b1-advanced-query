package com.kodaticketing.koda_ticket.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kodaticketing.koda_ticket.Exception.TicketNotFoundException;
import com.kodaticketing.koda_ticket.common.aspect.TrackExecutionTime;
import com.kodaticketing.koda_ticket.dto.ShowtimeRequest;
import com.kodaticketing.koda_ticket.dto.ShowtimeResponse;
import com.kodaticketing.koda_ticket.models.Movie;
import com.kodaticketing.koda_ticket.models.Seat;
import com.kodaticketing.koda_ticket.models.Showtime;
import com.kodaticketing.koda_ticket.models.ShowtimeSeat;
import com.kodaticketing.koda_ticket.models.ShowtimeSeatStatus;
import com.kodaticketing.koda_ticket.models.Studio;
import com.kodaticketing.koda_ticket.repositories.MovieRepository;
import com.kodaticketing.koda_ticket.repositories.SeatRepository;
import com.kodaticketing.koda_ticket.repositories.ShowtimeRepository;
import com.kodaticketing.koda_ticket.repositories.ShowtimeSeatRepository;
import com.kodaticketing.koda_ticket.repositories.StudioRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ShowtimeService {
    private final ShowtimeRepository showtimeRepository;
    private final MovieRepository movieRepository;
    private final StudioRepository studioRepository;
    private final SeatRepository seatRepository;
    private final ShowtimeSeatRepository showtimeSeatRepository;

    @TrackExecutionTime
    @Transactional
    public ShowtimeResponse create(ShowtimeRequest request) {
        Movie movie = movieRepository.findById(request.movieId())
            .orElseThrow(() -> new TicketNotFoundException(request.movieId()));

        Studio studio = studioRepository.findById(request.studioId())
            .orElseThrow(() -> new TicketNotFoundException(request.studioId()));

        LocalDateTime startTime = request.startTime();
        LocalDateTime endTime = startTime.plusMinutes(movie.getDurationMinutes());

        boolean isConflict = showtimeRepository.existsOverlappingSchedule(
            studio.getId(),
            startTime,
            endTime
        );

        if (isConflict) {
            throw new IllegalArgumentException(
                "Studio sudah memiliki jadwal tayang pada waktu tersebut"
            );
        }

        Showtime showtime = Showtime.builder()
            .movie(movie)
            .studio(studio)
            .startTime(startTime)
            .endTime(endTime)
            .build();

        Showtime savedShowtime = showtimeRepository.save(showtime);

        List<Seat> seats = seatRepository.findAllByStudio_Id(studio.getId());

        List<ShowtimeSeat> showtimeSeats = seats.stream()
            .map(seat -> ShowtimeSeat.builder()
                .showtime(savedShowtime)
                .seat(seat)
                .status(ShowtimeSeatStatus.AVAILABLE)
                .build())
            .toList();

        showtimeSeatRepository.saveAll(showtimeSeats);
        return ShowtimeResponse.from(savedShowtime);
    }
}
