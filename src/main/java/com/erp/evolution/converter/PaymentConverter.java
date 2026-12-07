package com.erp.evolution.converter;

import com.erp.evolution.beans.Order;
import com.erp.evolution.beans.Payment;
import com.erp.evolution.dto.PaymentDTO;

public final class PaymentConverter {

    private PaymentConverter() {
    }

    public static PaymentDTO toDto(Payment entity) {
        if (entity == null) {
            return null;
        }
        return new PaymentDTO(
                entity.getId(),
                entity.getOrder() != null ? entity.getOrder().getId() : null,
                entity.getPaymentMethod(),
                entity.getAmount(),
                entity.getStatus(),
                entity.getPaidAt(),
                entity.getCreatedAt());
    }

    public static Payment toEntity(PaymentDTO dto) {
        if (dto == null) {
            return null;
        }
        Payment entity = new Payment();
        entity.setId(dto.id());
        if (dto.orderId() != null) {
            Order order = new Order();
            order.setId(dto.orderId());
            entity.setOrder(order);
        }
        entity.setPaymentMethod(dto.paymentMethod());
        entity.setAmount(dto.amount());
        entity.setStatus(dto.status());
        entity.setPaidAt(dto.paidAt());
        entity.setCreatedAt(dto.createdAt());
        return entity;
    }
}
