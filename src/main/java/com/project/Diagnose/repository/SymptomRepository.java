package com.project.Diagnose.repository;

import com.project.Diagnose.entity.model.Symptom;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SymptomRepository extends JpaRepository<Symptom, Long> {
    Optional<Symptom> findBySymptomCode(String symptomCode);
    Page<Symptom> findBySymptomNameContainingIgnoringCase(String keyword, Pageable pageable);
}
