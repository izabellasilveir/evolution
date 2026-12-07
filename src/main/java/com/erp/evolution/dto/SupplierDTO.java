package com.erp.evolution.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record SupplierDTO(
        Long id,
        @NotBlank String name,
        @NotBlank String cpfCnpj,
        @NotBlank @Email String email,
        @NotBlank String phone,
        Boolean active,
        LocalDateTime createdAt) {
}
