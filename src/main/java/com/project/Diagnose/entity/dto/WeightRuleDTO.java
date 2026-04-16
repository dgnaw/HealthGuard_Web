package com.project.Diagnose.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WeightRuleDTO {
    private Long diseaseId;
    private Long symptomId;
    private Float weightScore; // Điểm trọng số từ 0.1 đến 1.0
}