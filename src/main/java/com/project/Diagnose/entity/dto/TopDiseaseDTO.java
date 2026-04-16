package com.project.Diagnose.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TopDiseaseDTO {
    private String diseaseName;
    private Long casesCount; // Số lượt được chẩn đoán ra bệnh này
}


