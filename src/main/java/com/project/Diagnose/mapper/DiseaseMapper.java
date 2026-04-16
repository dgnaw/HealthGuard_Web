package com.project.Diagnose.mapper;

import com.project.Diagnose.entity.dto.DiseaseDTO;
import com.project.Diagnose.entity.model.Disease;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface DiseaseMapper {
    DiseaseDTO toDTO(Disease disease);
    Disease toEntity(DiseaseDTO dto);

    @Mapping(target = "id", ignore = true)
    void updateEntityFromDTO(DiseaseDTO dto, @MappingTarget Disease entity);
}
