package com.erp.evolution.converter;

import com.erp.evolution.beans.CashMovement;
import com.erp.evolution.beans.CashRegister;
import com.erp.evolution.beans.User;
import com.erp.evolution.dto.CashMovementDTO;

public final class CashMovementConverter {

    private CashMovementConverter() {
    }

    public static CashMovementDTO toDto(CashMovement entity) {
        if (entity == null) {
            return null;
        }
        return new CashMovementDTO(
                entity.getId(),
                entity.getCashRegister() != null ? entity.getCashRegister().getId() : null,
                entity.getUser() != null ? entity.getUser().getId() : null,
                entity.getType(),
                entity.getAmount(),
                entity.getDescription(),
                entity.getCreatedAt());
    }

    public static CashMovement toEntity(CashMovementDTO dto) {
        if (dto == null) {
            return null;
        }
        CashMovement entity = new CashMovement();
        entity.setId(dto.id());
        if (dto.cashRegisterId() != null) {
            CashRegister cashRegister = new CashRegister();
            cashRegister.setId(dto.cashRegisterId());
            entity.setCashRegister(cashRegister);
        }
        if (dto.userId() != null) {
            User user = new User();
            user.setId(dto.userId());
            entity.setUser(user);
        }
        entity.setType(dto.type());
        entity.setAmount(dto.amount());
        entity.setDescription(dto.description());
        entity.setCreatedAt(dto.createdAt());
        return entity;
    }
}
