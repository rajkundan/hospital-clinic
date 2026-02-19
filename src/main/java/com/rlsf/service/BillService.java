package com.rlsf.service;

import com.rlsf.entity.Bill;
import com.rlsf.entity.BillItem;
import com.rlsf.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BillService {

    @Autowired
    private BillRepository billRepository;

    public Bill createBill(Bill bill) {
        bill.setBillNumber(generateBillNumber());
        bill.setBillDate(LocalDateTime.now());

        calculateBillTotals(bill);

        return billRepository.save(bill);
    }

    public Optional<Bill> getBillById(Long id) {
        return billRepository.findById(id);
    }

    public Optional<Bill> getBillByBillNumber(String billNumber) {
        return billRepository.findByBillNumber(billNumber);
    }

    public Page<Bill> getPatientBills(Long patientId, Pageable pageable) {
        return billRepository.findByPatientId(patientId, pageable);
    }

    public Optional<Bill> getBillByAppointment(Long appointmentId) {
        return billRepository.findByAppointmentId(appointmentId);
    }

    public Bill updateBill(Long id, Bill billDetails) {
        Bill bill = billRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bill not found"));

        bill.setDiscount(billDetails.getDiscount());
        bill.setDiscountPercentage(billDetails.getDiscountPercentage());
        bill.setTax(billDetails.getTax());
        bill.setTaxPercentage(billDetails.getTaxPercentage());
        bill.setNotes(billDetails.getNotes());

        calculateBillTotals(bill);

        return billRepository.save(bill);
    }

    public Bill addBillItem(Long billId, BillItem item) {
        Bill bill = billRepository.findById(billId)
                .orElseThrow(() -> new RuntimeException("Bill not found"));

        item.setBill(bill);
        item.setTotalPrice(item.getQuantity() * item.getUnitPrice() - item.getDiscount());
        bill.getItems().add(item);

        calculateBillTotals(bill);

        return billRepository.save(bill);
    }

    public Bill updatePayment(Long billId, Double amountPaid, Bill.PaymentMethod paymentMethod) {
        Bill bill = billRepository.findById(billId)
                .orElseThrow(() -> new RuntimeException("Bill not found"));

        bill.setAmountPaid(amountPaid);
        bill.setPaymentMethod(paymentMethod);
        bill.setBalanceAmount(bill.getTotalAmount() - amountPaid);

        if (bill.getBalanceAmount() <= 0) {
            bill.setPaymentStatus(Bill.PaymentStatus.PAID);
        } else if (amountPaid > 0) {
            bill.setPaymentStatus(Bill.PaymentStatus.PARTIAL);
        }

        return billRepository.save(bill);
    }

    public Double getTodayRevenue() {
        Double revenue = billRepository.getTodayRevenue();
        return revenue != null ? revenue : 0.0;
    }

    public Double getRevenueByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        Double revenue = billRepository.getRevenueByDateRange(startDate, endDate);
        return revenue != null ? revenue : 0.0;
    }

    public List<Bill> getBillsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return billRepository.findByDateRange(startDate, endDate);
    }

    public List<Bill> getPendingPayments() {
        return billRepository.findByPaymentStatus(Bill.PaymentStatus.PENDING);
    }

    public Long getPendingPaymentsCount() {
        return billRepository.countByPaymentStatus(Bill.PaymentStatus.PENDING);
    }

    private void calculateBillTotals(Bill bill) {
        double subtotal = bill.getItems().stream()
                .mapToDouble(BillItem::getTotalPrice)
                .sum();

        bill.setSubtotal(subtotal);

        double discount = bill.getDiscountPercentage() != null && bill.getDiscountPercentage() > 0
                ? subtotal * (bill.getDiscountPercentage() / 100)
                : (bill.getDiscount() != null ? bill.getDiscount() : 0.0);

        bill.setDiscount(discount);

        double afterDiscount = subtotal - discount;

        double tax = bill.getTaxPercentage() != null && bill.getTaxPercentage() > 0
                ? afterDiscount * (bill.getTaxPercentage() / 100)
                : (bill.getTax() != null ? bill.getTax() : 0.0);

        bill.setTax(tax);

        double total = afterDiscount + tax;
        bill.setTotalAmount(total);

        double balance = total - (bill.getAmountPaid() != null ? bill.getAmountPaid() : 0.0);
        bill.setBalanceAmount(balance);
    }

    private String generateBillNumber() {
        LocalDateTime now = LocalDateTime.now();
        String dateStr = now.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        long count = billRepository.count();
        String sequenceStr = String.format("%04d", count + 1);
        return "BILL" + dateStr + sequenceStr;
    }
}
