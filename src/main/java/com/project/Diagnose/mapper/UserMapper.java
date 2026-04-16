package com.project.Diagnose.mapper;

import com.project.Diagnose.entity.dto.UserResponseDTO;
import com.project.Diagnose.entity.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
    // Kéo role.id vào roleId và role.roleName vào roleName của DTO
    @Mapping(source = "role.id", target = "roleId")
    @Mapping(source = "role.roleName", target = "roleName")
    UserResponseDTO toDTO(User user);

}
