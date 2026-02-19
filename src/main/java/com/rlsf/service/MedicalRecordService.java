package com.rlsf.service;

import com.rlsf.entity.MedicalRecord;
import com.rlsf.entity.Prescription;
import com.rlsf.repository.MedicalRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MedicalRecordService {

    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    public MedicalRecord createMedicalRecord(MedicalRecord medicalRecord) {
        medicalRecord.setConsultationDate(LocalDateTime.now());
        return medicalRecordRepository.save(medicalRecord);
    }

    public Optional<MedicalRecord> getMedicalRecordById(Long id) {
        return medicalRecordRepository.findById(id);
    }

    public Page<MedicalRecord> getPatientMedicalRecords(Long patientId, Pageable pageable) {
        return medicalRecordRepository.findByPatientId(patientId, pageable);
    }

    public List<MedicalRecord> getPatientMedicalHistory(Long patientId) {
        return medicalRecordRepository.findByPatientIdOrderByConsultationDateDesc(patientId);
    }

    public Page<MedicalRecord> getDoctorMedicalRecords(Long doctorId, Pageable pageable) {
        return medicalRecordRepository.findByDoctorId(doctorId, pageable);
    }

    public Optional<MedicalRecord> getMedicalRecordByAppointment(Long appointmentId) {
        return medicalRecordRepository.findByAppointmentId(appointmentId);
    }

    public Optional<MedicalRecord> getLatestMedicalRecord(Long patientId) {
        return medicalRecordRepository.findLatestByPatientId(patientId);
    }

    public MedicalRecord updateMedicalRecord(Long id, MedicalRecord recordDetails) {
        MedicalRecord record = medicalRecordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medical record not found"));

        record.setWeight(recordDetails.getWeight());
        record.setHeight(recordDetails.getHeight());
        record.setBloodPressure(recordDetails.getBloodPressure());
        record.setTemperature(recordDetails.getTemperature());
        record.setHeartRate(recordDetails.getHeartRate());
        record.setRespiratoryRate(recordDetails.getRespiratoryRate());
        record.setOxygenSaturation(recordDetails.getOxygenSaturation());
        record.setBmi(recordDetails.getBmi());

        record.setChiefComplaint(recordDetails.getChiefComplaint());
        record.setSymptoms(recordDetails.getSymptoms());
        record.setHistoryOfPresentIllness(recordDetails.getHistoryOfPresentIllness());
        record.setPhysicalExamination(recordDetails.getPhysicalExamination());

        record.setDiagnosis(recordDetails.getDiagnosis());
        record.setProvisionalDiagnosis(recordDetails.getProvisionalDiagnosis());
        record.setDifferentialDiagnosis(recordDetails.getDifferentialDiagnosis());

        record.setTreatmentPlan(recordDetails.getTreatmentPlan());
        record.setFollowUpDate(recordDetails.getFollowUpDate());
        record.setFollowUpInstructions(recordDetails.getFollowUpInstructions());
        record.setDoctorNotes(recordDetails.getDoctorNotes());
        record.setSpecialInstructions(recordDetails.getSpecialInstructions());

        return medicalRecordRepository.save(record);
    }

    public MedicalRecord addPrescription(Long recordId, Prescription prescription) {
        MedicalRecord record = medicalRecordRepository.findById(recordId)
                .orElseThrow(() -> new RuntimeException("Medical record not found"));

        prescription.setMedicalRecord(record);
        record.getPrescriptions().add(prescription);

        return medicalRecordRepository.save(record);
    }

    public List<MedicalRecord> getMedicalRecordsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return medicalRecordRepository.findByDateRange(startDate, endDate);
    }

    public Long getTodayConsultationsCount(Long doctorId) {
        return medicalRecordRepository.countTodayConsultations(doctorId);
    }
}
