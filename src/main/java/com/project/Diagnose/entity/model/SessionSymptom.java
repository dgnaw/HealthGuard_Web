package com.project.Diagnose.entity.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "session_symptoms")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SessionSymptom {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "session_id", nullable = false)
    private DiagnosticSession diagnosticSession;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "symptom_id", nullable = false)
    private Symptom symptom;


    @Column(name = "duration_days")
    private Integer durationDays;

    @Column(name = "severity_level", length = 50)
    private String severityLevel;
}