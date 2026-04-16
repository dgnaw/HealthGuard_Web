package com.project.Diagnose.mapper;

import com.project.Diagnose.entity.dto.RoleDTO;
import com.project.Diagnose.entity.model.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface RoleMapper {

    RoleDTO toDTO(Role role);

    Role toEntity(RoleDTO dto);

    @Mapping(target = "id", ignore = true)
    void updateEntityFromDTO(RoleDTO dto, @MappingTarget Role entity);
}
