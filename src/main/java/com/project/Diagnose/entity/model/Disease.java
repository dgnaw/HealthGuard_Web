package com.project.Diagnose.entity.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "diseases")
public class Disease {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "disease_code", unique = true, length = 20)
    private String diseaseCode;

    @Column(name = "disease_name", nullable = false)
    private String diseaseName;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "treatment_advice", columnDefinition = "TEXT")
    private String treatmentAdvice;

    @OneToMany(mappedBy = "disease", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DiseaseSymptom> diseaseSymptoms = new ArrayList<>();

    @OneToMany(mappedBy = "disease", cascade = CascadeType.ALL)
    private List<DiagnosisResult> diagnosisResults = new ArrayList<>();
}