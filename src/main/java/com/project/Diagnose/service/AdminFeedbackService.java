package com.project.Diagnose.service;

import com.project.Diagnose.entity.dto.FeedbackResponseDTO;
import com.project.Diagnose.entity.model.Feedback;
import com.project.Diagnose.mapper.FeedbackMapper;
import com.project.Diagnose.repository.FeedbackRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

// UC10: Quản lý Phản hồi.
@Service
@RequiredArgsConstructor
public class AdminFeedbackService {

    private final FeedbackRepository feedbackRepository;
    private final FeedbackMapper feedbackMapper;

    // Lấy danh sách phản hồi (Phân trang và mới nhất xếp trước)
    public Page<FeedbackResponseDTO> getAllFeedbacks(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Feedback> feedbackPage = feedbackRepository.findAllByOrderByCreatedAtDesc(pageable);

        return feedbackPage.map(feedbackMapper::toDTO);
    }

    // Xem chi tiết 1 phản hồi (nếu Admin muốn bấm vào xem sâu hơn)
    public FeedbackResponseDTO getFeedbackById(Long id) {
        Feedback feedback = feedbackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy phản hồi với ID: " + id));
        return feedbackMapper.toDTO(feedback);
    }
}