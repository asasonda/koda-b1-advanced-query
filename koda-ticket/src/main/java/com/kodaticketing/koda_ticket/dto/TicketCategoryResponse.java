package com.kodaticketing.koda_ticket.dto;

import com.kodaticketing.koda_ticket.models.Category;
import com.kodaticketing.koda_ticket.models.Ticket;

public record TicketCategoryResponse (
    Long ticketId,
    Long categoryId,
    String categoryName
){
    public static TicketCategoryResponse from(Ticket ticket) {
        Category category = ticket.getCategory();

        if(category == null){
            return new TicketCategoryResponse(
                ticket.getId(), 
                null, 
                null);
        }

        return new TicketCategoryResponse(
            ticket.getId(), 
            category.getId(), 
            category.getName());
    }
}
