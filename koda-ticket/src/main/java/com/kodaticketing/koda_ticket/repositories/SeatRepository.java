package com.kodaticketing.koda_ticket.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kodaticketing.koda_ticket.models.Seat;

public interface  SeatRepository extends JpaRepository<Seat, Long> {
    
}
