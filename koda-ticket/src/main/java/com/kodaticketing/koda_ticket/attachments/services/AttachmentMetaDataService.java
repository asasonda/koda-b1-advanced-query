package com.kodaticketing.koda_ticket.attachments.services;

import java.io.IOException;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.kodaticketing.koda_ticket.attachments.models.TicketAttachment;
import com.kodaticketing.koda_ticket.attachments.repositories.AttachmentRepository;
import com.kodaticketing.koda_ticket.storage.services.FileStorageService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class AttachmentMetaDataService {
    private final AttachmentRepository repository;
    private final FileStorageService storageService;

    @Transactional
    public TicketAttachment create(TicketAttachment attachment){
        registerCompensation(attachment.getId());
        return repository.saveAndFlush(attachment);
    }

    @Transactional(readOnly = true)
    public Optional<TicketAttachment> find(UUID fileId, long ticketId){
        return repository.findByIdAndTicketId(fileId, ticketId);
    }

    private void registerCompensation(UUID fileId){
        TransactionSynchronizationManager.registerSynchronization(
            new TransactionSynchronization() {
                @Override
                public void afterCompletion(int status){
                    if (status == STATUS_ROLLED_BACK) {
                        cleanupStoredFile(fileId);
                    } else if (status == STATUS_UNKNOWN) {
                        log.error("Unknown attachment transaction status: fileId={}", fileId);
                    }
                }
            }
        );
    }

    private void cleanupStoredFile(UUID fileId){
        try {
            storageService.delete(fileId);
            log.warn("Attachment file removed after rollback: fileId={}", fileId);
        } catch (IOException | RuntimeException e) {
            log.error("Attachment compensation failed: fileId={}", fileId, e);
        }
    }
}
