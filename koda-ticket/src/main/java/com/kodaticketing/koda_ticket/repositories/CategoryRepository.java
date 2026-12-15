package com.kodaticketing.koda_ticket.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kodaticketing.koda_ticket.models.Category;

public interface  CategoryRepository extends JpaRepository<Category, Long> {
    
}
