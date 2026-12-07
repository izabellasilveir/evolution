package com.erp.evolution.dto;

import com.erp.evolution.enums.UserRole;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/** Não expõe a senha. Para cadastro/login use um DTO de autenticação à parte. */
public record UserDTO(
        String id,
        @NotBlank String login,
        @NotNull UserRole role) {
}
