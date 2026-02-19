package com.rlsf.dto;

import lombok.Data;

@Data
public class PrescriptionDTO {
    private Long id;
    private String medicineName;
    private String medicineType;
    private String dosage;
    private String frequency;
    private Integer duration;
    private String timing;
    private String instructions;
}
