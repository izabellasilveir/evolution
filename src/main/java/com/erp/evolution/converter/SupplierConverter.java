package com.erp.evolution.converter;

import com.erp.evolution.beans.Supplier;
import com.erp.evolution.dto.SupplierDTO;

public final class SupplierConverter {

    private SupplierConverter() {
    }

    public static SupplierDTO toDto(Supplier entity) {
        if (entity == null) {
            return null;
        }
        return new SupplierDTO(
                entity.getId(),
                entity.getName(),
                entity.getCpfCnpj(),
                entity.getEmail(),
                entity.getPhone(),
                entity.getActive(),
                entity.getCreatedAt());
    }

    public static Supplier toEntity(SupplierDTO dto) {
        if (dto == null) {
            return null;
        }
        Supplier entity = new Supplier();
        entity.setId(dto.id());
        entity.setName(dto.name());
        entity.setCpfCnpj(dto.cpfCnpj());
        entity.setEmail(dto.email());
        entity.setPhone(dto.phone());
        entity.setActive(dto.active());
        entity.setCreatedAt(dto.createdAt());
        return entity;
    }
}
