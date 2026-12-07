package com.erp.evolution.converter;

import com.erp.evolution.beans.Product;
import com.erp.evolution.beans.StockBalance;
import com.erp.evolution.dto.StockBalanceDTO;

public final class StockBalanceConverter {

    private StockBalanceConverter() {
    }

    public static StockBalanceDTO toDto(StockBalance entity) {
        if (entity == null) {
            return null;
        }
        return new StockBalanceDTO(
                entity.getId(),
                entity.getProduct() != null ? entity.getProduct().getId() : null,
                entity.getOnHand(),
                entity.getReserved());
    }

    /** Com @MapsId o id é derivado do product, então o id só é copiado se vier no DTO. */
    public static StockBalance toEntity(StockBalanceDTO dto) {
        if (dto == null) {
            return null;
        }
        StockBalance entity = new StockBalance();
        entity.setId(dto.id());
        if (dto.productId() != null) {
            Product product = new Product();
            product.setId(dto.productId());
            entity.setProduct(product);
        }
        entity.setOnHand(dto.onHand());
        entity.setReserved(dto.reserved());
        return entity;
    }
}
