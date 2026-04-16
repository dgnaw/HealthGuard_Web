package com.project.Diagnose.repository;

import com.project.Diagnose.entity.model.SessionSymptom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SessionSymptomRepository extends JpaRepository<SessionSymptom, Long> {
    List<SessionSymptom> findByDiagnosticSessionId(Long sessionId);
}
