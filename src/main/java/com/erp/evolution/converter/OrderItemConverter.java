package com.erp.evolution.converter;

import com.erp.evolution.beans.Order;
import com.erp.evolution.beans.OrderItem;
import com.erp.evolution.beans.Product;
import com.erp.evolution.dto.OrderItemDTO;

public final class OrderItemConverter {

    private OrderItemConverter() {
    }

    public static OrderItemDTO toDto(OrderItem entity) {
        if (entity == null) {
            return null;
        }
        return new OrderItemDTO(
                entity.getId(),
                entity.getOrder() != null ? entity.getOrder().getId() : null,
                entity.getProduct() != null ? entity.getProduct().getId() : null,
                entity.getQuantity(),
                entity.getDiscount(),
                entity.getPrice());
    }

    public static OrderItem toEntity(OrderItemDTO dto) {
        if (dto == null) {
            return null;
        }
        OrderItem entity = new OrderItem();
        entity.setId(dto.id());
        if (dto.orderId() != null) {
            Order order = new Order();
            order.setId(dto.orderId());
            entity.setOrder(order);
        }
        if (dto.productId() != null) {
            Product product = new Product();
            product.setId(dto.productId());
            entity.setProduct(product);
        }
        entity.setQuantity(dto.quantity());
        entity.setDiscount(dto.discount());
        entity.setPrice(dto.price());
        return entity;
    }
}
