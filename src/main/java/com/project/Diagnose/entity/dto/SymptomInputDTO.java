package com.project.Diagnose.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SymptomInputDTO {
    private Long symptomId;
    private Integer durationDays;
    private String severityLevel;
}
