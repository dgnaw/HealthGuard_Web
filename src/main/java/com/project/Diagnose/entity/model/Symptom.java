package com.project.Diagnose.entity.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "symptoms")
@NoArgsConstructor
@AllArgsConstructor
public class Symptom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "symptom_code", unique = true, length = 20)
    private String symptomCode;

    @Column(name = "symptom_name", nullable = false)
    private String symptomName;

    @Column(columnDefinition = "TEXT")
    private String description;

    @OneToMany(mappedBy = "symptom", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DiseaseSymptom> diseaseSymptoms = new ArrayList<>();


    @OneToMany(mappedBy = "symptom", cascade = CascadeType.ALL)
    private List<SessionSymptom> sessionSymptoms = new ArrayList<>();
}