package com.project.Diagnose.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DiseaseDTO {
    private Long id;
    private String diseaseCode;
    private String diseaseName;
    private String description;
    private String treatmentAdvice;
}
