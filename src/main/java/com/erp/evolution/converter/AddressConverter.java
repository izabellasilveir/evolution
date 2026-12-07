package com.erp.evolution.converter;

import com.erp.evolution.beans.Address;
import com.erp.evolution.beans.Customer;
import com.erp.evolution.dto.AddressDTO;

public final class AddressConverter {

    private AddressConverter() {
    }

    public static AddressDTO toDto(Address entity) {
        if (entity == null) {
            return null;
        }
        return new AddressDTO(
                entity.getId(),
                entity.getStreet(),
                entity.getNumber(),
                entity.getComplement(),
                entity.getNeighborhood(),
                entity.getCity(),
                entity.getState(),
                entity.getZipCode(),
                entity.getCountry(),
                entity.getCustomer() != null ? entity.getCustomer().getId() : null);
    }

    /** O customer é apenas uma referência com o id; o service deve carregá-lo se precisar. */
    public static Address toEntity(AddressDTO dto) {
        if (dto == null) {
            return null;
        }
        Address entity = new Address();
        entity.setId(dto.id());
        entity.setStreet(dto.street());
        entity.setNumber(dto.number());
        entity.setComplement(dto.complement());
        entity.setNeighborhood(dto.neighborhood());
        entity.setCity(dto.city());
        entity.setState(dto.state());
        entity.setZipCode(dto.zipCode());
        entity.setCountry(dto.country());
        if (dto.customerId() != null) {
            Customer customer = new Customer();
            customer.setId(dto.customerId());
            entity.setCustomer(customer);
        }
        return entity;
    }
}
