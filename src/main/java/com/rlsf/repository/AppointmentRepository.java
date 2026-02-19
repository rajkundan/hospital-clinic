package com.rlsf.repository;

import com.rlsf.entity.Appointment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    // Basic queries - Spring Data JPA generates these automatically
    List<Appointment> findByDoctorIdAndAppointmentDate(Long doctorId, LocalDate appointmentDate);

    Page<Appointment> findByDoctorId(Long doctorId, Pageable pageable);

    Page<Appointment> findByPatientId(Long patientId, Pageable pageable);

    // Get max queue number for a specific date
    @Query("SELECT COALESCE(MAX(a.queueNumber), 0) FROM Appointment a WHERE a.appointmentDate = :date")
    Integer getMaxQueueNumber(@Param("date") LocalDate date);

    // Find appointments by date and status
    List<Appointment> findByAppointmentDateAndStatus(LocalDate date, Appointment.AppointmentStatus status);

    // Alternative method name (if your service uses this)
    default List<Appointment> findByDateAndStatus(LocalDate date, Appointment.AppointmentStatus status) {
        return findByAppointmentDateAndStatus(date, status);
    }

    // Count today's queue (appointments that are not completed/cancelled)
    @Query("SELECT COUNT(a) FROM Appointment a WHERE a.appointmentDate = :date AND a.status NOT IN ('COMPLETED', 'CANCELLED')")
    Integer countTodayQueue(@Param("date") LocalDate date);

    // Count all appointments by date
    @Query("SELECT COUNT(a) FROM Appointment a WHERE a.appointmentDate = :date")
    Long countAppointmentsByDate(@Param("date") LocalDate date);

    // Find appointments in date range
    @Query("SELECT a FROM Appointment a WHERE a.appointmentDate BETWEEN :startDate AND :endDate ORDER BY a.appointmentDate DESC")
    List<Appointment> findByDateRange(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

    // Find max queue number for specific doctor and date
    @Query("SELECT COALESCE(MAX(a.queueNumber), 0) FROM Appointment a WHERE a.doctor.id = :doctorId AND a.appointmentDate = :date")
    Integer findMaxQueueNumberForDate(@Param("doctorId") Long doctorId, @Param("date") LocalDate date);

    // Find max sequence for appointment number generation
//    @Query(value = "SELECT COALESCE(MAX(CAST(SUBSTRING(appointment_number, 12, 3) AS INTEGER)), 0) FROM appointments WHERE SUBSTRING(appointment_number, 4, 8) = :date", nativeQuery = true)
//    Integer findMaxSequenceForDate(@Param("date") String date);
    @Query(value = """
    SELECT COALESCE(MAX(CAST(SUBSTRING(appointment_number, 12, 3) AS SIGNED)),0)FROM appointments
    WHERE SUBSTRING(appointment_number, 4, 8) = :date""", nativeQuery = true)
    Integer findMaxSequenceForDate(@Param("date") String date);

    // Count appointments by date and status list
    @Query("SELECT COUNT(a) FROM Appointment a WHERE a.appointmentDate = :date AND a.status IN :statuses")
    Integer countByAppointmentDateAndStatusIn(@Param("date") LocalDate date, @Param("statuses") List<Appointment.AppointmentStatus> statuses);
}