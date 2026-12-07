package com.erp.evolution.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.erp.evolution.enums.StatusEnum;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record PurchaseDTO(
        Long id,
        @NotNull Long supplierId,
        @NotNull String userId,
        @NotNull StatusEnum status,
        @NotNull BigDecimal total,
        BigDecimal discount,
        LocalDateTime purchaseDate,
        LocalDateTime createdAt,
        @Valid List<PurchaseItemDTO> items) {
}
