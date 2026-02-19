package com.rlsf.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class MedicalRecordDTO {
    private Long id;
    private PatientDTO patient;
    private UserDTO doctor;
    private LocalDateTime consultationDate;

    // Vitals
    private Double weight;
    private Double height;
    private String bloodPressure;
    private Double temperature;
    private Integer heartRate;
    private Integer respiratoryRate;
    private Integer oxygenSaturation;
    private Double bmi;

    // Clinical
    private String chiefComplaint;
    private String symptoms;
    private String diagnosis;
    private String treatmentPlan;
    private LocalDateTime followUpDate;
    private String doctorNotes;

    private List<PrescriptionDTO> prescriptions;
}
