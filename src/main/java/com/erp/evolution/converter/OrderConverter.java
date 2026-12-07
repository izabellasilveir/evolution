package com.erp.evolution.converter;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.erp.evolution.beans.Customer;
import com.erp.evolution.beans.Order;
import com.erp.evolution.beans.OrderItem;
import com.erp.evolution.beans.Payment;
import com.erp.evolution.dto.OrderDTO;
import com.erp.evolution.dto.OrderItemDTO;
import com.erp.evolution.dto.PaymentDTO;

public final class OrderConverter {

    private OrderConverter() {
    }

    public static OrderDTO toDto(Order entity) {
        if (entity == null) {
            return null;
        }
        List<OrderItemDTO> items = entity.getOrderItems() == null ? null
                : entity.getOrderItems().stream().map(OrderItemConverter::toDto).toList();
        List<PaymentDTO> payments = entity.getPayments() == null ? null
                : entity.getPayments().stream().map(PaymentConverter::toDto).toList();
        return new OrderDTO(
                entity.getId(),
                entity.getCustomer() != null ? entity.getCustomer().getId() : null,
                entity.getStatus(),
                entity.getTotal(),
                entity.getDiscount(),
                items,
                payments);
    }

    public static Order toEntity(OrderDTO dto) {
        if (dto == null) {
            return null;
        }
        Order entity = new Order();
        entity.setId(dto.id());
        if (dto.customerId() != null) {
            Customer customer = new Customer();
            customer.setId(dto.customerId());
            entity.setCustomer(customer);
        }
        entity.setStatus(dto.status());
        entity.setTotal(dto.total());
        entity.setDiscount(dto.discount());
        if (dto.items() != null) {
            List<OrderItem> items = dto.items().stream()
                    .map(OrderItemConverter::toEntity)
                    .peek(i -> i.setOrder(entity)) // lado dono do relacionamento (cascade ALL)
                    .collect(Collectors.toCollection(ArrayList::new));
            entity.setOrderItems(items);
        }
        if (dto.payments() != null) {
            List<Payment> payments = dto.payments().stream()
                    .map(PaymentConverter::toEntity)
                    .peek(p -> p.setOrder(entity))
                    .collect(Collectors.toCollection(ArrayList::new));
            entity.setPayments(payments);
        }
        return entity;
    }
}
