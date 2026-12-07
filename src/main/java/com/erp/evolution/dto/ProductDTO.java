package com.erp.evolution.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;

public record ProductDTO(
        Long id,
        String sku,
        Integer minStock,
        String barcode,
        @NotBlank String name,
        BigDecimal costPrice,
        BigDecimal salePrice) {
}
