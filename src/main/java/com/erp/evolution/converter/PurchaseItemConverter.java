package com.erp.evolution.converter;

import com.erp.evolution.beans.Product;
import com.erp.evolution.beans.Purchase;
import com.erp.evolution.beans.PurchaseItem;
import com.erp.evolution.dto.PurchaseItemDTO;

public final class PurchaseItemConverter {

    private PurchaseItemConverter() {
    }

    public static PurchaseItemDTO toDto(PurchaseItem entity) {
        if (entity == null) {
            return null;
        }
        return new PurchaseItemDTO(
                entity.getId(),
                entity.getPurchase() != null ? entity.getPurchase().getId() : null,
                entity.getProduct() != null ? entity.getProduct().getId() : null,
                entity.getQuantity(),
                entity.getUnitCost(),
                entity.getTotal());
    }

    public static PurchaseItem toEntity(PurchaseItemDTO dto) {
        if (dto == null) {
            return null;
        }
        PurchaseItem entity = new PurchaseItem();
        entity.setId(dto.id());
        if (dto.purchaseId() != null) {
            Purchase purchase = new Purchase();
            purchase.setId(dto.purchaseId());
            entity.setPurchase(purchase);
        }
        if (dto.productId() != null) {
            Product product = new Product();
            product.setId(dto.productId());
            entity.setProduct(product);
        }
        entity.setQuantity(dto.quantity());
        entity.setUnitCost(dto.unitCost());
        entity.setTotal(dto.total());
        return entity;
    }
}
