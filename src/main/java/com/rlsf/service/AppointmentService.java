package com.rlsf.service;



import com.rlsf.entity.Appointment;
import com.rlsf.entity.Patient;
import com.rlsf.entity.User;
import com.rlsf.repository.AppointmentRepository;
import com.rlsf.repository.PatientRepository;
import com.rlsf.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private UserRepository userRepository;

    public Appointment createAppointment(Appointment appointment, Long patientId, Long doctorId, Long createdById) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        User doctor = userRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        User createdBy = userRepository.findById(createdById)
                .orElseThrow(() -> new RuntimeException("User not found"));

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setCreatedBy(createdBy);
        appointment.setAppointmentNumber(generateUniqueAppointmentNumber());

        if (appointment.getAppointmentType() == Appointment.AppointmentType.WALK_IN &&
                appointment.getAppointmentDate().equals(LocalDate.now())) {

            // FIX: Use the correct method name
            Integer maxQueueNumber = appointmentRepository.findMaxQueueNumberForDate(
                    doctor.getId(),
                    appointment.getAppointmentDate()
            );
            appointment.setQueueNumber(maxQueueNumber != null ? maxQueueNumber + 1 : 1);
        }

        return appointmentRepository.save(appointment);
    }

    public Optional<Appointment> getAppointmentById(Long id) {
        return appointmentRepository.findById(id);
    }

    public List<Appointment> getTodayQueue() {
        return appointmentRepository.findByDateAndStatus(
                LocalDate.now(),
                Appointment.AppointmentStatus.CHECKED_IN
        );
    }

    public List<Appointment> getDoctorQueue(Long doctorId) {
        LocalDate today = LocalDate.now();

        // FIX: Use the simple method that Spring generates automatically
        return appointmentRepository.findByDoctorIdAndAppointmentDate(doctorId, today);
    }

    public Page<Appointment> getPatientAppointments(Long patientId, Pageable pageable) {
        return appointmentRepository.findByPatientId(patientId, pageable);
    }

    public Page<Appointment> getDoctorAppointments(Long doctorId, Pageable pageable) {
        return appointmentRepository.findByDoctorId(doctorId, pageable);
    }

    public Appointment checkIn(Long appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        appointment.setStatus(Appointment.AppointmentStatus.CHECKED_IN);
        appointment.setCheckedInAt(LocalDateTime.now());

        if (appointment.getQueueNumber() == null) {
            Integer maxQueueNumber = appointmentRepository.findMaxQueueNumberForDate(
                    appointment.getDoctor().getId(),
                    appointment.getAppointmentDate()
            );
            appointment.setQueueNumber(maxQueueNumber != null ? maxQueueNumber + 1 : 1);
        }

        return appointmentRepository.save(appointment);
    }

    public Appointment startConsultation(Long appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        appointment.setStatus(Appointment.AppointmentStatus.IN_CONSULTATION);
        appointment.setConsultationStartedAt(LocalDateTime.now());

        if (appointment.getCheckedInAt() != null) {
            long waitingMinutes = java.time.Duration.between(
                    appointment.getCheckedInAt(),
                    LocalDateTime.now()
            ).toMinutes();
            appointment.setWaitingTime((int) waitingMinutes);
        }

        return appointmentRepository.save(appointment);
    }

    public Appointment completeConsultation(Long appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        appointment.setStatus(Appointment.AppointmentStatus.COMPLETED);
        appointment.setConsultationCompletedAt(LocalDateTime.now());

        return appointmentRepository.save(appointment);
    }

    public Appointment cancelAppointment(Long appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        appointment.setStatus(Appointment.AppointmentStatus.CANCELLED);
        return appointmentRepository.save(appointment);
    }
    public Long getTodayAppointmentsCount() {
        return appointmentRepository.countAppointmentsByDate(LocalDate.now());
    }

    public Integer getTodayQueueCount() {
        return appointmentRepository.countTodayQueue(LocalDate.now());
    }
    public Long getAppointmentCountByDate(LocalDate date) {
        return appointmentRepository.countAppointmentsByDate(date);
    }

    public List<Appointment> getAppointmentsByDateRange(LocalDate startDate, LocalDate endDate) {
        return appointmentRepository.findByDateRange(startDate, endDate);
    }

//    private String generateAppointmentNumber() {
//        LocalDateTime now = LocalDateTime.now();
//        String dateStr = now.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
//        Long count = appointmentRepository.countAppointmentsByDate(LocalDate.now());
//        String sequenceStr = String.format("%03d", count + 1);
//        return "APT" + dateStr + sequenceStr;
//    }
private String generateUniqueAppointmentNumber() {
    String date = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
    String prefix = "APT" + date;

    // Find the highest sequence number for today
    Integer maxSequence = appointmentRepository.findMaxSequenceForDate(date);

    // Increment sequence
    int nextSequence = (maxSequence != null ? maxSequence : 0) + 1;

    // Format with leading zeros (e.g., 001, 002, 003)
    return prefix + String.format("%03d", nextSequence);
}
}
