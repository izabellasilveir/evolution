package com.erp.evolution.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.erp.evolution.enums.PaymentMethodEnum;
import com.erp.evolution.enums.StatusEnum;

import jakarta.validation.constraints.NotNull;

public record PaymentDTO(
        Long id,
        @NotNull UUID orderId,
        @NotNull PaymentMethodEnum paymentMethod,
        @NotNull BigDecimal amount,
        @NotNull StatusEnum status,
        LocalDateTime paidAt,
        LocalDateTime createdAt) {
}
