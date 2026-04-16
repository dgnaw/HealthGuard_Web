package com.project.Diagnose.service;

import com.project.Diagnose.entity.dto.HistoryDetailDTO;
import com.project.Diagnose.entity.dto.HistoryListDTO;
import com.project.Diagnose.entity.model.DiagnosisResult;
import com.project.Diagnose.entity.model.DiagnosticSession;
import com.project.Diagnose.entity.model.SessionSymptom;
import com.project.Diagnose.repository.DiagnosisResultRepository;
import com.project.Diagnose.repository.DiagnosticSessionRepository;
import com.project.Diagnose.repository.SessionSymptomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

// UC04: Xem lịch sử & Lời khuyên (History & Advice).
@Service
@RequiredArgsConstructor
public class PatientHistoryService {

    private final DiagnosticSessionRepository sessionRepository;
    private final SessionSymptomRepository sessionSymptomRepository;
    private final DiagnosisResultRepository diagnosisResultRepository;

    // 1. Lấy danh sách tổng quan các lần khám
    public Page<HistoryListDTO> getMyHistoryList(String username, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<DiagnosticSession> sessions = sessionRepository.findByUserUsernameOrderByCreatedAtDesc(username, pageable);

        return sessions.map(session -> {
            HistoryListDTO dto = new HistoryListDTO();
            dto.setSessionId(session.getId());
            dto.setCreatedAt(session.getCreatedAt());
            dto.setStatus(session.getStatus());
            return dto;
        });
    }

    // 2. Lấy chi tiết 1 lần khám (Gồm cả Triệu chứng đầu vào và Kết quả chẩn đoán)
    public HistoryDetailDTO getHistoryDetail(String username, Long sessionId) {
        // Kiểm tra an toàn: Lấy session dựa trên cả ID và Username để chống xem trộm
        DiagnosticSession session = sessionRepository.findByIdAndUserUsername(sessionId, username)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy dữ liệu hoặc bạn không có quyền xem lịch sử này!"));

        HistoryDetailDTO detailDTO = new HistoryDetailDTO();
        detailDTO.setSessionId(session.getId());
        detailDTO.setCreatedAt(session.getCreatedAt());

        // Lấy danh sách triệu chứng đã chọn
        List<SessionSymptom> symptoms = sessionSymptomRepository.findByDiagnosticSessionId(sessionId);
        List<HistoryDetailDTO.SymptomItem> symptomItems = new ArrayList<>();
        for (SessionSymptom s : symptoms) {
            HistoryDetailDTO.SymptomItem item = new HistoryDetailDTO.SymptomItem();
            item.setSymptomName(s.getSymptom().getSymptomName());
            item.setDurationDays(s.getDurationDays());
            item.setSeverityLevel(s.getSeverityLevel());
            symptomItems.add(item);
        }
        detailDTO.setSymptoms(symptomItems);

        // Lấy danh sách kết quả bệnh
        List<DiagnosisResult> results = diagnosisResultRepository.findByDiagnosticSessionId(sessionId);
        List<HistoryDetailDTO.ResultItem> resultItems = new ArrayList<>();
        for (DiagnosisResult r : results) {
            HistoryDetailDTO.ResultItem item = new HistoryDetailDTO.ResultItem();
            item.setDiseaseName(r.getDisease().getDiseaseName());
            item.setProbabilityPercentage(r.getProbabilityPercentage());
            item.setTreatmentAdvice(r.getDisease().getTreatmentAdvice());
            resultItems.add(item);
        }
        detailDTO.setResults(resultItems);

        return detailDTO;
    }
}