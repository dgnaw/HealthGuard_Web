package com.project.Diagnose.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SymptomDTO {
    private Long id;
    private String symptomCode;
    private String symptomName;
    private String description;
}
