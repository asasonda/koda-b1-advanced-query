package com.kodaticketing.koda_ticket.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kodaticketing.koda_ticket.models.Cinema;

public interface CinemaRepository extends JpaRepository<Cinema, Long> {
    
}
