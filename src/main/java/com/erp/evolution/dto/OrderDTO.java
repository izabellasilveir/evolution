package com.erp.evolution.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import com.erp.evolution.enums.StatusEnum;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record OrderDTO(
        UUID id,
        @NotNull Long customerId,
        @NotNull StatusEnum status,
        @NotNull BigDecimal total,
        BigDecimal discount,
        @Valid List<OrderItemDTO> items,
        List<PaymentDTO> payments) {
}
