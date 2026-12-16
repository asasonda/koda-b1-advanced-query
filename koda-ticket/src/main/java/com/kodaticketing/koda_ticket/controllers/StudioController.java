package com.kodaticketing.koda_ticket.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.kodaticketing.koda_ticket.dto.StudioRequest;
import com.kodaticketing.koda_ticket.dto.StudioResponse;
import com.kodaticketing.koda_ticket.dto.UpdateRequest;
import com.kodaticketing.koda_ticket.services.StudioService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/studio")
@RequiredArgsConstructor
public class StudioController {
    private final StudioService service;

    @GetMapping
    public List<StudioResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public StudioResponse findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudioResponse create(@Valid @RequestBody StudioRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public StudioResponse update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
