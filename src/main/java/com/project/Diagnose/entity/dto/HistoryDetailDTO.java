package com.project.Diagnose.entity.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

// DTO dung khi click vao de xem chi tiet 1 phien kham
@Data
public class HistoryDetailDTO {
    private Long sessionId;
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
    private LocalDateTime createdAt;

    private List<SymptomItem> symptoms;
    private List<ResultItem> results;

    @Data
    public static class SymptomItem {
        private String symptomName;
        private Integer durationDays;
        private String severityLevel;
    }

    @Data
    public static class ResultItem {
        private String diseaseName;
        private Float probabilityPercentage;
        private String treatmentAdvice;
    }
}