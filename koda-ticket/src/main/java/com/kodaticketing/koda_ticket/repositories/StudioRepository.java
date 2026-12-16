package com.kodaticketing.koda_ticket.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kodaticketing.koda_ticket.models.Studio;

public interface  StudioRepository extends JpaRepository<Studio, Long> {
    
}
