package com.rlsf.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name = "prescriptions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medical_record_id", nullable = false)
    private MedicalRecord medicalRecord;

    @Column(nullable = false, length = 255)
    private String medicineName;

    @Column(length = 50)
    private String medicineType;

    @Column(nullable = false, length = 100)
    private String dosage;

    @Column(nullable = false, length = 100)
    private String frequency;

    @Column(nullable = false)
    private Integer duration;

    @Column(length = 100)
    private String timing;

    @Column(columnDefinition = "TEXT")
    private String instructions;

    @Column(length = 50)
    private String route;

    private Integer quantity;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private PrescriptionStatus status = PrescriptionStatus.ACTIVE;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public enum PrescriptionStatus {
        ACTIVE,
        COMPLETED,
        DISCONTINUED
    }
}
