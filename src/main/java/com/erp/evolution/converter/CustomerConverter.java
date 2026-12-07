package com.erp.evolution.converter;

import java.util.List;

import com.erp.evolution.beans.Address;
import com.erp.evolution.beans.Customer;
import com.erp.evolution.dto.AddressDTO;
import com.erp.evolution.dto.CustomerDTO;

public final class CustomerConverter {

    private CustomerConverter() {
    }

    public static CustomerDTO toDto(Customer entity) {
        if (entity == null) {
            return null;
        }
        List<AddressDTO> addresses = entity.getAddress() == null ? null
                : entity.getAddress().stream().map(AddressConverter::toDto).toList();
        return new CustomerDTO(entity.getId(), entity.getName(), entity.getCpf(),
                entity.getPhone(), entity.getEmail(), addresses);
    }

    public static Customer toEntity(CustomerDTO dto) {
        if (dto == null) {
            return null;
        }
        Customer entity = new Customer();
        entity.setId(dto.id());
        entity.setName(dto.name());
        entity.setCpf(dto.cpf());
        entity.setPhone(dto.phone());
        entity.setEmail(dto.email());
        if (dto.addresses() != null) {
            List<Address> addresses = dto.addresses().stream()
                    .map(AddressConverter::toEntity)
                    .peek(a -> a.setCustomer(entity)) // lado dono do relacionamento (cascade ALL)
                    .collect(java.util.stream.Collectors.toCollection(java.util.ArrayList::new));
            entity.setAddress(addresses);
        }
        return entity;
    }
}
