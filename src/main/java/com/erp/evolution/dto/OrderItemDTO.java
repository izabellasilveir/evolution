package com.erp.evolution.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;

public record OrderItemDTO(
        Long id,
        String orderId,
        @NotNull Long productId,
        @NotNull Integer quantity,
        BigDecimal discount,
        @NotNull BigDecimal price) {
}
