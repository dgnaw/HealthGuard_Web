package com.project.Diagnose.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DiagnosticResponseDTO {
    private Long sessionId;
    private List<ResultResponseDTO> results;
}
