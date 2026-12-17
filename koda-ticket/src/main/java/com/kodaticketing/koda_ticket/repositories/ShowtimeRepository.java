package com.kodaticketing.koda_ticket.repositories;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.kodaticketing.koda_ticket.models.Showtime;

public interface ShowtimeRepository extends JpaRepository<Showtime, Long> {
    @Query("""
        SELECT CASE WHEN COUNT(s) > 0 THEN true ELSE false END
        FROM Showtime s
        WHERE s.studio.id = :studioId
        AND s.startTime < :requestedEnd
        AND s.endTime > :requestedStart
    """)
    boolean existsOverlappingSchedule(
        @Param("studioId") Long studioId,
        @Param("requestedStart") LocalDateTime requestedStart,
        @Param("requestedEnd") LocalDateTime requestedEnd
    );

    @Query("""
        SELECT CASE WHEN COUNT(s) > 0 THEN true ELSE false END
        FROM Showtime s
        WHERE s.studio.id = :studioId
        AND s.id <> :showtimeId
        AND s.startTime < :requestedEnd
        AND s.endTime > :requestedStart
    """)
    boolean existsOverlappingScheduleForUpdate(
        @Param("studioId") Long studioId,
        @Param("showtimeId") Long showtimeId,
        @Param("requestedStart") LocalDateTime requestedStart,
        @Param("requestedEnd") LocalDateTime requestedEnd
    );
}
