package com.rlsf.repository;

import com.rlsf.entity.MedicalRecord;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long> {

    Page<MedicalRecord> findByPatientId(Long patientId, Pageable pageable);

    List<MedicalRecord> findByPatientIdOrderByConsultationDateDesc(Long patientId);

    Page<MedicalRecord> findByDoctorId(Long doctorId, Pageable pageable);

    Optional<MedicalRecord> findByAppointmentId(Long appointmentId);

    @Query("SELECT m FROM MedicalRecord m WHERE m.patient.id = :patientId " +
            "ORDER BY m.consultationDate DESC LIMIT 1")
    Optional<MedicalRecord> findLatestByPatientId(@Param("patientId") Long patientId);

    @Query("SELECT m FROM MedicalRecord m WHERE m.consultationDate BETWEEN :startDate AND :endDate")
    List<MedicalRecord> findByDateRange(@Param("startDate") LocalDateTime startDate,
                                        @Param("endDate") LocalDateTime endDate);

    @Query("SELECT COUNT(m) FROM MedicalRecord m WHERE m.doctor.id = :doctorId " +
            "AND DATE(m.consultationDate) = CURRENT_DATE")
    Long countTodayConsultations(@Param("doctorId") Long doctorId);
}
