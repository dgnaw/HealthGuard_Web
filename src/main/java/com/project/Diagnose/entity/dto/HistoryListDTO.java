package com.project.Diagnose.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

// Dung cho man hinh danh sach tong quan
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HistoryListDTO {
    private Long sessionId;
    private LocalDateTime createdAt;
    private String status;
}
