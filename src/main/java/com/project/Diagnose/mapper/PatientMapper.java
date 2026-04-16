package com.project.Diagnose.mapper;

import com.project.Diagnose.entity.dto.PatientProfileDTO;
import com.project.Diagnose.entity.model.Patient;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface PatientMapper {
    PatientProfileDTO toDTO(Patient patient);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    void updateEntityFromDTO(PatientProfileDTO dto, @MappingTarget Patient entity);
}
