package com.project.Diagnose.entity.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "disease_symptoms", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"disease_id", "symptom_id"})
})
public class DiseaseSymptom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "disease_id", nullable = false)
    private Disease disease;

    @ManyToOne(fetch = FetchType.LAZY)
    // Đã sửa thành số ít "symptom_id"
    @JoinColumn(name = "symptom_id", nullable = false)
    private Symptom symptom;

    // Nên map rõ tên cột dưới DB
    @Column(name = "weight_score")
    private Float weightScore;
}