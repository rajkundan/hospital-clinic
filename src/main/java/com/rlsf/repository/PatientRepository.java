package com.rlsf.repository;

import com.rlsf.entity.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    Optional<Patient> findByPatientId(String patientId);
    Optional<Patient> findByPhoneNumber(String phoneNumber);

    Boolean existsByPatientId(String patientId);
    Boolean existsByPhoneNumber(String phoneNumber);

    Page<Patient> findByActiveTrue(Pageable pageable);

    @Query("SELECT p FROM Patient p WHERE " +
            "LOWER(p.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(p.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(p.patientId) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "p.phoneNumber LIKE CONCAT('%', :searchTerm, '%')")
    Page<Patient> searchPatients(@Param("searchTerm") String searchTerm, Pageable pageable);

    @Query("SELECT COUNT(p) FROM Patient p WHERE p.active = true")
    Long countActivePatients();
}
