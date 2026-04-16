package com.project.Diagnose.controller;

import com.project.Diagnose.entity.dto.DashboardStatsDTO;
import com.project.Diagnose.service.StatisticService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/statistics")
@CrossOrigin(origins = "*", maxAge = 3600)
@RequiredArgsConstructor
public class StatisticController {

    private final StatisticService statisticService;

    @GetMapping("/dashboard")
    public ResponseEntity<DashboardStatsDTO> getDashboardStats() {
        DashboardStatsDTO stats = statisticService.getDashboardStatistics();
        return ResponseEntity.ok(stats);
    }
}