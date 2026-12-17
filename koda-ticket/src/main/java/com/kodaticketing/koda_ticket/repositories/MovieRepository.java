package com.kodaticketing.koda_ticket.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kodaticketing.koda_ticket.models.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    
}
