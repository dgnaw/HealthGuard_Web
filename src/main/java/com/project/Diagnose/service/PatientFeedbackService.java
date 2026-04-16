package com.project.Diagnose.service;

import com.project.Diagnose.entity.dto.FeedbackRequestDTO;
import com.project.Diagnose.entity.dto.FeedbackResponseDTO;
import com.project.Diagnose.entity.model.DiagnosticSession;
import com.project.Diagnose.entity.model.Feedback;
import com.project.Diagnose.entity.model.User;
import com.project.Diagnose.mapper.FeedbackMapper;
import com.project.Diagnose.repository.DiagnosticSessionRepository;
import com.project.Diagnose.repository.FeedbackRepository;
import com.project.Diagnose.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

//UC05: Gửi phản hồi (Feedback)
@Service
@RequiredArgsConstructor
public class PatientFeedbackService {

    private final FeedbackRepository feedbackRepository;
    private final UserRepository userRepository;
    private final DiagnosticSessionRepository sessionRepository;
    private final FeedbackMapper feedbackMapper;

    @Transactional
    public FeedbackResponseDTO submitFeedback(String username, FeedbackRequestDTO request) {

        // 1. Tìm user đang đăng nhập
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Lỗi xác thực người dùng!"));

        // 2. Khởi tạo đối tượng Feedback mới
        Feedback feedback = new Feedback();
        feedback.setUser(user);
        feedback.setComments(request.getComments()); // Chỉ lưu nội dung comment

        // 3. Nếu có gửi kèm sessionId, kiểm tra quyền sở hữu
        if (request.getSessionId() != null) {
            DiagnosticSession session = sessionRepository.findByIdAndUserUsername(request.getSessionId(), username)
                    .orElseThrow(() -> new RuntimeException("Phiên khám không tồn tại hoặc không thuộc về bạn!"));

            feedback.setDiagnosticSession(session);
        }

        // 4. Lưu xuống Database
        Feedback savedFeedback = feedbackRepository.save(feedback);

        return feedbackMapper.toDTO(savedFeedback);
    }
}
