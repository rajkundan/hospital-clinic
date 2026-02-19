package com.rlsf.controller;

import com.rlsf.dto.AppointmentRequest;
import com.rlsf.entity.Appointment;
import com.rlsf.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @PostMapping
    public ResponseEntity<Appointment> createAppointment(@RequestBody AppointmentRequest request) {
        Appointment appointment = new Appointment();
        appointment.setAppointmentDate(request.getAppointmentDate());
        appointment.setAppointmentTime(request.getAppointmentTime());
        appointment.setAppointmentType(request.getAppointmentType());
        appointment.setReasonForVisit(request.getReasonForVisit());
        appointment.setNotes(request.getNotes());

        Appointment savedAppointment = appointmentService.createAppointment(
                appointment,
                request.getPatientId(),
                request.getDoctorId(),
                request.getCreatedById()
        );

        return new ResponseEntity<>(savedAppointment, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getAppointmentById(@PathVariable Long id) {
        return appointmentService.getAppointmentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/queue/today")
    public ResponseEntity<List<Appointment>> getTodayQueue() {
        List<Appointment> queue = appointmentService.getTodayQueue();
        return ResponseEntity.ok(queue);
    }

    @GetMapping("/queue/doctor/{doctorId}")
    public ResponseEntity<List<Appointment>> getDoctorQueue(@PathVariable Long doctorId) {
        List<Appointment> queue = appointmentService.getDoctorQueue(doctorId);
        return ResponseEntity.ok(queue);
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<Page<Appointment>> getPatientAppointments(
            @PathVariable Long patientId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Appointment> appointments = appointmentService.getPatientAppointments(patientId, pageable);
        return ResponseEntity.ok(appointments);
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<Page<Appointment>> getDoctorAppointments(
            @PathVariable Long doctorId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Appointment> appointments = appointmentService.getDoctorAppointments(doctorId, pageable);
        return ResponseEntity.ok(appointments);
    }

    @PutMapping("/{id}/check-in")
    public ResponseEntity<Appointment> checkIn(@PathVariable Long id) {
        Appointment appointment = appointmentService.checkIn(id);
        return ResponseEntity.ok(appointment);
    }

    @PutMapping("/{id}/start-consultation")
    public ResponseEntity<Appointment> startConsultation(@PathVariable Long id) {
        Appointment appointment = appointmentService.startConsultation(id);
        return ResponseEntity.ok(appointment);
    }

    @PutMapping("/{id}/complete")
    public ResponseEntity<Appointment> completeConsultation(@PathVariable Long id) {
        Appointment appointment = appointmentService.completeConsultation(id);
        return ResponseEntity.ok(appointment);
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<Appointment> cancelAppointment(@PathVariable Long id) {
        Appointment appointment = appointmentService.cancelAppointment(id);
        return ResponseEntity.ok(appointment);
    }

    @GetMapping("/queue/count")
    public ResponseEntity<Integer> getTodayQueueCount() {
        Integer count = appointmentService.getTodayQueueCount();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/count/date/{date}")
    public ResponseEntity<Long> getAppointmentCountByDate(@PathVariable String date) {
        LocalDate localDate = LocalDate.parse(date);
        Long count = appointmentService.getAppointmentCountByDate(localDate);
        return ResponseEntity.ok(count);
    }
}
