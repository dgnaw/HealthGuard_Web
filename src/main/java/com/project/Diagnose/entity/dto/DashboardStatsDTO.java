package com.project.Diagnose.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardStatsDTO {
    private Long totalDiagnosticSessions; // Tổng số ca chẩn đoán
    private Long totalUsers;              // Tổng số người dùng hệ thống
    private List<TopDiseaseDTO> top5Diseases; // Top 5 bệnh phổ biến nhất
}
