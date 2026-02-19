package com.rlsf.repository;



import com.rlsf.entity.Bill;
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
public interface BillRepository extends JpaRepository<Bill, Long> {

    Optional<Bill> findByBillNumber(String billNumber);

    Page<Bill> findByPatientId(Long patientId, Pageable pageable);

    Optional<Bill> findByAppointmentId(Long appointmentId);

    @Query("SELECT b FROM Bill b WHERE b.billDate BETWEEN :startDate AND :endDate")
    List<Bill> findByDateRange(@Param("startDate") LocalDateTime startDate,
                               @Param("endDate") LocalDateTime endDate);

    @Query("SELECT SUM(b.totalAmount) FROM Bill b WHERE DATE(b.billDate) = CURRENT_DATE " +
            "AND b.paymentStatus = 'PAID'")
    Double getTodayRevenue();

    @Query("SELECT SUM(b.totalAmount) FROM Bill b WHERE b.billDate BETWEEN :startDate AND :endDate " +
            "AND b.paymentStatus = 'PAID'")
    Double getRevenueByDateRange(@Param("startDate") LocalDateTime startDate,
                                 @Param("endDate") LocalDateTime endDate);

    @Query("SELECT COUNT(b) FROM Bill b WHERE b.paymentStatus = :status")
    Long countByPaymentStatus(@Param("status") Bill.PaymentStatus status);

    List<Bill> findByPaymentStatus(Bill.PaymentStatus status);
}
