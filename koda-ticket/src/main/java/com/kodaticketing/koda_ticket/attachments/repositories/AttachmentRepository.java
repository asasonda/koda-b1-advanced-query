package com.kodaticketing.koda_ticket.attachments.repositories;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kodaticketing.koda_ticket.attachments.models.TicketAttachment;

public interface  AttachmentRepository extends JpaRepository<TicketAttachment, UUID> {
    // boolean insertIfAbsent(TicketAttachment attachment);
    // Optional<TicketAttachment> findById(UUID fileId);
    Optional<TicketAttachment> findByIdAndTicketId(UUID id, long ticketId);
}
