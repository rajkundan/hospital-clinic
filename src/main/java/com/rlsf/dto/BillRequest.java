package com.rlsf.dto;

import lombok.Data;

@Data
public class BillRequest {
    private Long patientId;
    private Long appointmentId;
    private Long createdById;
}
