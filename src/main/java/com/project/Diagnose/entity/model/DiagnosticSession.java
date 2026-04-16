package com.project.Diagnose.entity.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "diagnostic_sessions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DiagnosticSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @OneToMany(mappedBy = "diagnosticSession", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DiagnosisResult> diagnosisResults = new ArrayList<>();

    @OneToMany(mappedBy = "diagnosticSession", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SessionSymptom> sessionSymptoms = new ArrayList<>();

    @OneToMany(mappedBy = "diagnosticSession", cascade = CascadeType.ALL)
    private List<Feedback> feedbacks = new ArrayList<>();

    @Column(length = 10)
    private String status;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

}