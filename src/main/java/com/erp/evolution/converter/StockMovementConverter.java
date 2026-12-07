package com.erp.evolution.converter;

import com.erp.evolution.beans.Customer;
import com.erp.evolution.beans.Product;
import com.erp.evolution.beans.StockMovement;
import com.erp.evolution.dto.StockMovementDTO;

public final class StockMovementConverter {

    private StockMovementConverter() {
    }

    public static StockMovementDTO toDto(StockMovement entity) {
        if (entity == null) {
            return null;
        }
        return new StockMovementDTO(
                entity.getId(),
                entity.getProduct() != null ? entity.getProduct().getId() : null,
                entity.getCustomer() != null ? entity.getCustomer().getId() : null,
                entity.getQuantity(),
                entity.getCreatedAt());
    }

    public static StockMovement toEntity(StockMovementDTO dto) {
        if (dto == null) {
            return null;
        }
        StockMovement entity = new StockMovement();
        entity.setId(dto.id());
        if (dto.productId() != null) {
            Product product = new Product();
            product.setId(dto.productId());
            entity.setProduct(product);
        }
        if (dto.customerId() != null) {
            Customer customer = new Customer();
            customer.setId(dto.customerId());
            entity.setCustomer(customer);
        }
        entity.setQuantity(dto.quantity());
        entity.setCreatedAt(dto.createdAt());
        return entity;
    }
}
