package com.kodaticketing.koda_ticket.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kodaticketing.koda_ticket.models.ShowtimeSeat;

public interface ShowtimeSeatRepository extends JpaRepository<ShowtimeSeat, Long> {
    
}
