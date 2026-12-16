package com.kodaticketing.koda_ticket.Exception;

public class TicketNotFoundException extends RuntimeException {
    public TicketNotFoundException(long id) {
        super("ID "+ id + " was not found");
    }
}
