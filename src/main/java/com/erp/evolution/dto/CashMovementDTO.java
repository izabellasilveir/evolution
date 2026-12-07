package com.erp.evolution.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.erp.evolution.enums.CashMovementTypeEnum;

import jakarta.validation.constraints.NotNull;

public record CashMovementDTO(
        String id,
        @NotNull Long cashRegisterId,
        @NotNull String userId,
        @NotNull CashMovementTypeEnum type,
        @NotNull BigDecimal amount,
        String description,
        LocalDateTime createdAt) {
}
