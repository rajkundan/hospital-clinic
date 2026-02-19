package com.rlsf.dto;

import com.rlsf.entity.Patient;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class PatientDTO {
    private Long id;
    private String patientId;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private Integer age;
    private Patient.Gender gender;
    private String phoneNumber;
    private String email;
    private String address;
    private String bloodGroup;
    private String medicalHistory;
    private String allergies;
    private String emergencyContactName;
    private String emergencyContactNumber;
    private String emergencyContactRelation;
    private Boolean active;
    private LocalDateTime registeredAt;
}
