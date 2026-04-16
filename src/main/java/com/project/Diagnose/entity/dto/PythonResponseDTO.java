package com.project.Diagnose.entity.dto;

import lombok.Data;

@Data
public class PythonResponseDTO {
    private String diseaseCode;
    private Float probability;
}