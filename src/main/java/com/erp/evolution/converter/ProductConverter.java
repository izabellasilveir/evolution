package com.erp.evolution.converter;

import com.erp.evolution.beans.Product;
import com.erp.evolution.dto.ProductDTO;

public final class ProductConverter {

    private ProductConverter() {
    }

    public static ProductDTO toDto(Product entity) {
        if (entity == null) {
            return null;
        }
        return new ProductDTO(entity.getId(), entity.getSku(), entity.getMinStock(),
                entity.getBarcode(), entity.getName(), entity.getCostPrice(), entity.getSalePrice());
    }

    public static Product toEntity(ProductDTO dto) {
        if (dto == null) {
            return null;
        }
        Product entity = new Product();
        entity.setId(dto.id());
        entity.setSku(dto.sku());
        entity.setMinStock(dto.minStock());
        entity.setBarcode(dto.barcode());
        entity.setName(dto.name());
        entity.setCostPrice(dto.costPrice());
        entity.setSalePrice(dto.salePrice());
        return entity;
    }
}
