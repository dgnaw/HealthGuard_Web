package com.project.Diagnose.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResultResponseDTO {
    private String diseaseName;
    private Float probabilityPercentage; // Tỷ lệ % mắc bệnh
    private String treatmentAdvice; // Lời khuyên
}
