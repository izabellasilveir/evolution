package com.erp.evolution.dto;

import jakarta.validation.constraints.NotNull;

public record StockBalanceDTO(
        Long id,
        @NotNull Long productId,
        @NotNull Integer onHand,
        @NotNull Integer reserved) {
}
