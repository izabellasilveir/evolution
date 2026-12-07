package com.erp.evolution.dto;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CustomerDTO(
        Long id,
        @NotBlank String name,
        @NotBlank String cpf,
        @NotBlank String phone,
        @NotBlank @Email String email,
        @Valid List<AddressDTO> addresses) {
}
