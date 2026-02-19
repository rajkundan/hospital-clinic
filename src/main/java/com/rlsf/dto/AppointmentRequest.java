package com.rlsf.dto;


import com.rlsf.entity.Appointment;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class AppointmentRequest {
    private Long patientId;
    private Long doctorId;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
    private Appointment.AppointmentType appointmentType;
    private String reasonForVisit;
    private String notes;
    private Long createdById;
}
