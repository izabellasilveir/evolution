package com.erp.evolution.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;

public record PurchaseItemDTO(
        Long id,
        Long purchaseId,
        @NotNull Long productId,
        @NotNull Integer quantity,
        @NotNull BigDecimal unitCost,
        @NotNull BigDecimal total) {
}
