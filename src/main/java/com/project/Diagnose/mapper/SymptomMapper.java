package com.project.Diagnose.mapper;

import com.project.Diagnose.entity.dto.SymptomDTO;
import com.project.Diagnose.entity.model.Symptom;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface SymptomMapper {
    SymptomDTO toDTO(Symptom symptom);
    Symptom toEntity(SymptomDTO symptomDTO);

    @Mapping(target = "id", ignore = true)
    void updateEntityFromDTO(SymptomDTO dto, @MappingTarget Symptom entity);
}
