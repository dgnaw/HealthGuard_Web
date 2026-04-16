package com.project.Diagnose.repository;

import com.project.Diagnose.entity.model.Disease;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface DiseaseRepository extends JpaRepository<Disease, Long> {
    Optional<Disease> findByDiseaseCode(String diseaseCode);

    Page<Disease> findByDiseaseNameContainingIgnoreCase(String keyword, Pageable pageable);
}
