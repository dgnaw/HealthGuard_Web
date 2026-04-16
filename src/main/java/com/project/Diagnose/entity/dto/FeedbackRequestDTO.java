package com.project.Diagnose.entity.dto;

import lombok.Data;

@Data
public class FeedbackRequestDTO {
    // ID phiên khám (Có thể null nếu người dùng chỉ góp ý chung về hệ thống)
    private Long sessionId;

    // Nội dung phản hồi chi tiết
    private String comments;
}