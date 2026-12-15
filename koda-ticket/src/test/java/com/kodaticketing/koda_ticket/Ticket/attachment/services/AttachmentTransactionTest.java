package com.kodaticketing.koda_ticket.Ticket.attachment.services;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.ActiveProfiles;

import com.kodaticketing.koda_ticket.attachments.models.TicketAttachment;
import com.kodaticketing.koda_ticket.attachments.repositories.AttachmentRepository;
import com.kodaticketing.koda_ticket.attachments.services.AttachmentMetaDataService;
import com.kodaticketing.koda_ticket.storage.services.FileStorageService;

@SpringBootTest
@ActiveProfiles("dev")
class AttachmentTransactionTest {

    @TempDir
    Path temporaryDirectory;

    @Autowired
    private FileStorageService storageService;

    @Autowired
    private AttachmentMetaDataService metaDataService;

    @Autowired
    private AttachmentRepository repository;

    @Test
    void shouldRemoveFileWhenMetadataTransactionRollBack() throws IOException {
        UUID fileId = UUID.randomUUID();
        Path stagedFile = temporaryDirectory.resolve("test.bin");

        Files.writeString(stagedFile, "Attachment rollback test");

        long size = Files.size(stagedFile);
        storageService.store(fileId, stagedFile);

        try {
            TicketAttachment attachment = new TicketAttachment(
                    fileId,
                    -1L,
                    "test.bin",
                    "application/octet-stream",
                    size,
                    Instant.now());

            assertThrows(DataIntegrityViolationException.class, () -> metaDataService.create(attachment));
            assertFalse(repository.existsById(fileId));
            assertThrows(IOException.class, () -> storageService.load(fileId));
        } finally {
            storageService.delete(fileId);
        }
    }
}