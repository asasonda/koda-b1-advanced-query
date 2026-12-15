package com.kodaticketing.koda_ticket.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kodaticketing.koda_ticket.dto.AssignTicketCategoryRequest;
import com.kodaticketing.koda_ticket.dto.TicketCategoryResponse;
import com.kodaticketing.koda_ticket.services.TicketCategory;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/api/v1/ticket/{id}/category")
@RequiredArgsConstructor
public class TicketCategoryController {
    private final TicketCategory service;

    @PutMapping
    public ResponseEntity<TicketCategoryResponse> assignTicketCategory(
        @PathVariable("id") @Positive long id, 
        @Valid @RequestBody AssignTicketCategoryRequest request) {

        var response = service.assignCategory(id,request.categoryId());

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<TicketCategoryResponse> findCategory(
        @PathVariable("id") @Positive long id
    ) {
        var response = service.findCategory(id);
        return ResponseEntity.ok(response);
    }
    
}
