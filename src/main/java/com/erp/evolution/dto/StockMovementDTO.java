package com.erp.evolution.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;

public record StockMovementDTO(
        Long id,
        @NotNull Long productId,
        Long customerId,
        @NotNull Integer quantity,
        LocalDateTime createdAt) {
}
