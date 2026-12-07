package com.erp.evolution.converter;

import com.erp.evolution.beans.User;
import com.erp.evolution.dto.UserDTO;

public final class UserConverter {

    private UserConverter() {
    }

    public static UserDTO toDto(User entity) {
        if (entity == null) {
            return null;
        }
        return new UserDTO(entity.getId(), entity.getLogin(), entity.getRole());
    }

    /** A senha não vem no DTO: deve ser definida (e codificada) pelo service. */
    public static User toEntity(UserDTO dto) {
        if (dto == null) {
            return null;
        }
        User entity = new User();
        entity.setId(dto.id());
        entity.setLogin(dto.login());
        entity.setRole(dto.role());
        return entity;
    }
}
