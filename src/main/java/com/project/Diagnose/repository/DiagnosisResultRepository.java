package com.project.Diagnose.repository;

import com.project.Diagnose.entity.dto.TopDiseaseDTO;
import com.project.Diagnose.entity.model.DiagnosisResult;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DiagnosisResultRepository extends JpaRepository<DiagnosisResult, Long> {
    List<DiagnosisResult> findByDiagnosticSessionId(Long sessionId);
    // Câu lệnh JPQL đếm số lần mỗi bệnh xuất hiện trong kết quả chẩn đoán, sắp xếp giảm dần
    @Query("SELECT new com.project.Diagnose.entity.dto.TopDiseaseDTO(d.diseaseName, COUNT(dr.id)) " +
            "FROM DiagnosisResult dr JOIN dr.disease d " +
            "GROUP BY d.diseaseName " +
            "ORDER BY COUNT(dr.id) DESC")
    List<TopDiseaseDTO> findTopDiseases(Pageable pageable);
}
