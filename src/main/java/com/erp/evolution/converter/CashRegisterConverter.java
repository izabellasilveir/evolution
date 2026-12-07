package com.erp.evolution.converter;

import com.erp.evolution.beans.CashRegister;
import com.erp.evolution.dto.CashRegisterDTO;

public final class CashRegisterConverter {

    private CashRegisterConverter() {
    }

    public static CashRegisterDTO toDto(CashRegister entity) {
        if (entity == null) {
            return null;
        }
        return new CashRegisterDTO(entity.getId(), entity.getOpeningBalance(),
                entity.getClosingBalance(), entity.getOpenedAt(), entity.getClosedAt(),
            entity.getUser().getId(), entity.getStatus());
    }

    public static CashRegister toEntity(CashRegisterDTO dto) {
        if (dto == null) {
            return null;
        }
        CashRegister entity = new CashRegister();
        entity.setId(dto.id());
        entity.setOpeningBalance(dto.openingBalance());
        entity.setClosingBalance(dto.closingBalance());
        entity.setOpenedAt(dto.openedAt());
        entity.setClosedAt(dto.closedAt());
        return entity;
    }
}
