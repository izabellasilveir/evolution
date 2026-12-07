package com.erp.evolution.converter;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.erp.evolution.beans.Purchase;
import com.erp.evolution.beans.PurchaseItem;
import com.erp.evolution.beans.Supplier;
import com.erp.evolution.beans.User;
import com.erp.evolution.dto.PurchaseDTO;
import com.erp.evolution.dto.PurchaseItemDTO;

public final class PurchaseConverter {

    private PurchaseConverter() {
    }

    public static PurchaseDTO toDto(Purchase entity) {
        if (entity == null) {
            return null;
        }
        List<PurchaseItemDTO> items = entity.getPurchaseItems() == null ? null
                : entity.getPurchaseItems().stream().map(PurchaseItemConverter::toDto).toList();
        return new PurchaseDTO(
                entity.getId(),
                entity.getSupplier() != null ? entity.getSupplier().getId() : null,
                entity.getUser() != null ? entity.getUser().getId() : null,
                entity.getStatus(),
                entity.getTotal(),
                entity.getDiscount(),
                entity.getPurchaseDate(),
                entity.getCreatedAt(),
                items);
    }

    public static Purchase toEntity(PurchaseDTO dto) {
        if (dto == null) {
            return null;
        }
        Purchase entity = new Purchase();
        entity.setId(dto.id());
        if (dto.supplierId() != null) {
            Supplier supplier = new Supplier();
            supplier.setId(dto.supplierId());
            entity.setSupplier(supplier);
        }
        if (dto.userId() != null) {
            User user = new User();
            user.setId(dto.userId());
            entity.setUser(user);
        }
        entity.setStatus(dto.status());
        entity.setTotal(dto.total());
        entity.setDiscount(dto.discount());
        entity.setPurchaseDate(dto.purchaseDate());
        entity.setCreatedAt(dto.createdAt());
        if (dto.items() != null) {
            List<PurchaseItem> items = dto.items().stream()
                    .map(PurchaseItemConverter::toEntity)
                    .peek(i -> i.setPurchase(entity)) // lado dono do relacionamento (cascade ALL)
                    .collect(Collectors.toCollection(ArrayList::new));
            entity.setPurchaseItems(items);
        }
        return entity;
    }
}
