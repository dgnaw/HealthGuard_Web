package com.project.Diagnose.service;

import com.project.Diagnose.entity.dto.DashboardStatsDTO;
import com.project.Diagnose.entity.dto.TopDiseaseDTO;
import com.project.Diagnose.repository.DiagnosisResultRepository;
import com.project.Diagnose.repository.DiagnosticSessionRepository;
import com.project.Diagnose.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

//UC09: Xem thống kê hệ thống
@Service
@RequiredArgsConstructor
public class StatisticService {
    private final UserRepository userRepository;
    private final DiagnosticSessionRepository sessionRepository;
    private final DiagnosisResultRepository resultRepository;

    public DashboardStatsDTO getDashboardStatistics(){
        DashboardStatsDTO stats = new DashboardStatsDTO();
        stats.setTotalUsers(userRepository.count()); // Lấy tổng số người dùng
        stats.setTotalDiagnosticSessions(sessionRepository.count()); // Lấy tổng số ca chẩn đoán (phiên khám)

        // Lấy Top 5 bệnh lý được chẩn đoán nhiều nhất
        // Dùng PageRequest.of(0, 5) để giới hạn tương đương lệnh LIMIT 5 trong SQL
        List<TopDiseaseDTO> topDiseases = resultRepository.findTopDiseases(PageRequest.of(0,5));
        stats.setTop5Diseases(topDiseases);
        return stats;
    }
}
