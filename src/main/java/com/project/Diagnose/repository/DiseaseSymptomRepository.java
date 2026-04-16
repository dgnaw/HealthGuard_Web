package com.project.Diagnose.repository;

import com.project.Diagnose.entity.model.DiseaseSymptom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DiseaseSymptomRepository extends JpaRepository<DiseaseSymptom, Long> {
    List<DiseaseSymptom> findByDiseaseId(Long diseaseId);
    Optional<DiseaseSymptom> findByDiseaseIdAndSymptomId(Long diseaseId, Long symptomId);
}
