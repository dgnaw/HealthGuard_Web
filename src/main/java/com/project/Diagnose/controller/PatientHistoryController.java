package com.project.Diagnose.controller;

import com.project.Diagnose.entity.dto.HistoryDetailDTO;
import com.project.Diagnose.entity.dto.HistoryListDTO;
import com.project.Diagnose.service.PatientHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/patient/history")
@CrossOrigin(origins = "*", maxAge = 3600)
@RequiredArgsConstructor
public class PatientHistoryController {

    private final PatientHistoryService historyService;

    // Xem danh sách lịch sử
    @GetMapping
    public ResponseEntity<Page<HistoryListDTO>> getMyHistory(
            Principal principal,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        String username = principal.getName();
        return ResponseEntity.ok(historyService.getMyHistoryList(username, page, size));
    }

    // Xem chi tiết 1 lần khám cụ thể
    @GetMapping("/{sessionId}")
    public ResponseEntity<HistoryDetailDTO> getHistoryDetail(
            Principal principal,
            @PathVariable Long sessionId) {

        String username = principal.getName();
        return ResponseEntity.ok(historyService.getHistoryDetail(username, sessionId));
    }
}