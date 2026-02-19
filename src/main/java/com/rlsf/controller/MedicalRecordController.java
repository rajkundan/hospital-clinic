package com.rlsf.controller;

import com.rlsf.entity.MedicalRecord;
import com.rlsf.service.MedicalRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medical-records")
@CrossOrigin(origins = "*")
public class MedicalRecordController {

    @Autowired
    private MedicalRecordService medicalRecordService;

    @PostMapping
    public ResponseEntity<MedicalRecord> createMedicalRecord(@RequestBody MedicalRecord medicalRecord) {
        MedicalRecord savedRecord = medicalRecordService.createMedicalRecord(medicalRecord);
        return new ResponseEntity<>(savedRecord, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicalRecord> getMedicalRecordById(@PathVariable Long id) {
        return medicalRecordService.getMedicalRecordById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<Page<MedicalRecord>> getPatientMedicalRecords(
            @PathVariable Long patientId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<MedicalRecord> records = medicalRecordService.getPatientMedicalRecords(patientId, pageable);
        return ResponseEntity.ok(records);
    }

    @GetMapping("/patient/{patientId}/history")
    public ResponseEntity<List<MedicalRecord>> getPatientMedicalHistory(@PathVariable Long patientId) {
        List<MedicalRecord> history = medicalRecordService.getPatientMedicalHistory(patientId);
        return ResponseEntity.ok(history);
    }

    @GetMapping("/patient/{patientId}/latest")
    public ResponseEntity<MedicalRecord> getLatestMedicalRecord(@PathVariable Long patientId) {
        return medicalRecordService.getLatestMedicalRecord(patientId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<Page<MedicalRecord>> getDoctorMedicalRecords(
            @PathVariable Long doctorId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<MedicalRecord> records = medicalRecordService.getDoctorMedicalRecords(doctorId, pageable);
        return ResponseEntity.ok(records);
    }

    @GetMapping("/appointment/{appointmentId}")
    public ResponseEntity<MedicalRecord> getMedicalRecordByAppointment(@PathVariable Long appointmentId) {
        return medicalRecordService.getMedicalRecordByAppointment(appointmentId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<MedicalRecord> updateMedicalRecord(
            @PathVariable Long id,
            @RequestBody MedicalRecord medicalRecord) {
        MedicalRecord updatedRecord = medicalRecordService.updateMedicalRecord(id, medicalRecord);
        return ResponseEntity.ok(updatedRecord);
    }

    @GetMapping("/doctor/{doctorId}/today-count")
    public ResponseEntity<Long> getTodayConsultationsCount(@PathVariable Long doctorId) {
        Long count = medicalRecordService.getTodayConsultationsCount(doctorId);
        return ResponseEntity.ok(count);
    }
}
