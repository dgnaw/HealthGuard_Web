package com.project.Diagnose.repository;

import com.project.Diagnose.entity.model.DiagnosticSession;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DiagnosticSessionRepository extends JpaRepository<DiagnosticSession, Long> {
    // 1. Lấy danh sách lịch sử của 1 user cụ thể (Phân trang và xếp mới nhất lên đầu)
    Page<DiagnosticSession> findByUserUsernameOrderByCreatedAtDesc(String username, Pageable pageable);

    // 2. Tìm chính xác 1 phiên khám, bắt buộc phải khớp với username (Chống truy cập trái phép)
    Optional<DiagnosticSession> findByIdAndUserUsername(Long id, String username);
}
