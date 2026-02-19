package com.rlsf.controller;

import com.rlsf.dto.BillRequest;
import com.rlsf.dto.PaymentRequest;
import com.rlsf.entity.Bill;
import com.rlsf.entity.BillItem;
import com.rlsf.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/bills")
@CrossOrigin(origins = "*")
public class BillController {

    @Autowired
    private BillService billService;

    @PostMapping
    public ResponseEntity<Bill> createBill(@RequestBody BillRequest request) {
        Bill bill = new Bill();
        // Set bill properties from request
        Bill savedBill = billService.createBill(bill);
        return new ResponseEntity<>(savedBill, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Bill> getBillById(@PathVariable Long id) {
        return billService.getBillById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/bill-number/{billNumber}")
    public ResponseEntity<Bill> getBillByBillNumber(@PathVariable String billNumber) {
        return billService.getBillByBillNumber(billNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<Page<Bill>> getPatientBills(
            @PathVariable Long patientId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Bill> bills = billService.getPatientBills(patientId, pageable);
        return ResponseEntity.ok(bills);
    }

    @GetMapping("/appointment/{appointmentId}")
    public ResponseEntity<Bill> getBillByAppointment(@PathVariable Long appointmentId) {
        return billService.getBillByAppointment(appointmentId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Bill> updateBill(
            @PathVariable Long id,
            @RequestBody Bill bill) {
        Bill updatedBill = billService.updateBill(id, bill);
        return ResponseEntity.ok(updatedBill);
    }

    @PostMapping("/{id}/items")
    public ResponseEntity<Bill> addBillItem(
            @PathVariable Long id,
            @RequestBody BillItem item) {
        Bill updatedBill = billService.addBillItem(id, item);
        return ResponseEntity.ok(updatedBill);
    }

    @PutMapping("/{id}/payment")
    public ResponseEntity<Bill> updatePayment(
            @PathVariable Long id,
            @RequestBody PaymentRequest request) {
        Bill updatedBill = billService.updatePayment(
                id,
                request.getAmountPaid(),
                request.getPaymentMethod()
        );
        return ResponseEntity.ok(updatedBill);
    }

    @GetMapping("/revenue/today")
    public ResponseEntity<Double> getTodayRevenue() {
        Double revenue = billService.getTodayRevenue();
        return ResponseEntity.ok(revenue);
    }

    @GetMapping("/revenue/range")
    public ResponseEntity<Double> getRevenueByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        Double revenue = billService.getRevenueByDateRange(startDate, endDate);
        return ResponseEntity.ok(revenue);
    }

    @GetMapping("/pending")
    public ResponseEntity<List<Bill>> getPendingPayments() {
        List<Bill> bills = billService.getPendingPayments();
        return ResponseEntity.ok(bills);
    }

    @GetMapping("/pending/count")
    public ResponseEntity<Long> getPendingPaymentsCount() {
        Long count = billService.getPendingPaymentsCount();
        return ResponseEntity.ok(count);
    }
}
