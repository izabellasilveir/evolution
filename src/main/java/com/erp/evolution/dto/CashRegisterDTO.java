package com.erp.evolution.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;

public record CashRegisterDTO(
        Long id,
        @NotNull BigDecimal openingBalance,
        BigDecimal closingBalance,
        LocalDateTime openedAt,
        LocalDateTime closedAt) {
}
