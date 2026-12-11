package com.kodaticketing.koda_ticket.Ticket.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import com.kodaticketing.koda_ticket.models.Ticket;
import com.kodaticketing.koda_ticket.repositories.TicketRepository;

import jakarta.persistence.EntityManager;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class TicketRepositoryTest {
    @Autowired
    private TicketRepository repository;

    @Autowired
    private EntityManager entityManager;

    @Test
    void shouldDemonstrateEntityLifecycle(){
        // Transient
        Ticket ticket = new Ticket("LifeCycle Ticket", new BigDecimal("50000"), 10);
        assertFalse(entityManager.contains(ticket));
        System.out.println("TRANSIENT");

        // Managed
        entityManager.persist(ticket);
        assertTrue(entityManager.contains(ticket));
        assertNotNull(ticket.getId());
        System.out.println("MANAGED");

        // sinkronisasi ke db
        entityManager.flush();

        // Datached
        entityManager.detach(ticket);
        assertFalse(entityManager.contains(ticket));
        System.out.println("DETACHED");

        ticket.updateDetail("Ucup", new BigDecimal("20000"), 15);

        // Merge kembali ke managed
        Ticket managedTicket = entityManager.merge(ticket);
        assertTrue(entityManager.contains(managedTicket));
        assertFalse(entityManager.contains(ticket));
        assertNotSame(ticket, managedTicket);
        assertEquals("Ucup", managedTicket.getEvenName());


        // remove
        Long id = managedTicket.getId();
        entityManager.remove(managedTicket);
        entityManager.flush();
        entityManager.clear();

        assertTrue(repository.findById(id).isEmpty());
        System.out.println("REMOVED");
    }
}
