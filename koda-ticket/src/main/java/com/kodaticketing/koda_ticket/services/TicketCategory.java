package com.kodaticketing.koda_ticket.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kodaticketing.koda_ticket.Exception.CategoryNotFoundException;
import com.kodaticketing.koda_ticket.common.aspect.TrackExecutionTime;
import com.kodaticketing.koda_ticket.dto.TicketCategoryResponse;
import com.kodaticketing.koda_ticket.models.Category;
import com.kodaticketing.koda_ticket.models.Ticket;
import com.kodaticketing.koda_ticket.repositories.CategoryRepository;
import com.kodaticketing.koda_ticket.repositories.TicketRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TicketCategory {
    private final TicketRepository ticketRepository;
    private final CategoryRepository categoryRepository;

    private Ticket requireTicket(long ticketId){
        return ticketRepository
                .findById(ticketId)
                .orElseThrow(() -> new CategoryNotFoundException(ticketId));
    }

    private Category requireCategory(long categoryId){
        return categoryRepository
                .findById(categoryId)
                .orElseThrow(() -> new CategoryNotFoundException(categoryId));
    }


    @TrackExecutionTime
    @Transactional
    public TicketCategoryResponse assignCategory(
        long ticketId, long categoryId
    ) {
        Ticket ticket = requireTicket(ticketId);
        Category category = requireCategory(categoryId);
        ticket.assignCategory(category);

        return TicketCategoryResponse.from(ticket);
    }

    @TrackExecutionTime
    @Transactional(readOnly = true)
    public TicketCategoryResponse findCategory(long ticketId){
        Ticket ticket = requireTicket(ticketId);
        return TicketCategoryResponse.from(ticket);
    }
}