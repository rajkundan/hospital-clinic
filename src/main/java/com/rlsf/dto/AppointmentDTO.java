package com.rlsf.dto;

import com.rlsf.entity.Appointment;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class AppointmentDTO {
    private Long id;
    private String appointmentNumber;
    private PatientDTO patient;
    private UserDTO doctor;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
    private Appointment.AppointmentType appointmentType;
    private Appointment.AppointmentStatus status;
    private String reasonForVisit;
    private String notes;
    private Integer queueNumber;
    private LocalDateTime checkedInAt;
    private LocalDateTime consultationStartedAt;
    private LocalDateTime consultationCompletedAt;
    private Integer waitingTime;
}
