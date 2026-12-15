package com.kodaticketing.koda_ticket.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AssignTicketCategoryRequest(
    @NotNull(message = "category id is required")
    @Positive(message = "category id must be positive")
    Long categoryId
) {}
