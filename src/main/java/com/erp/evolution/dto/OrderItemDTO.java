package com.erp.evolution.dto;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.validation.constraints.NotNull;

public record OrderItemDTO(
        Long id,
        UUID orderId,
        @NotNull Long productId,
        @NotNull Integer quantity,
        BigDecimal discount,
        @NotNull BigDecimal price) {
}
