package com.rlsf.dto;



import com.rlsf.entity.Bill;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class BillDTO {
    private Long id;
    private String billNumber;
    private PatientDTO patient;
    private LocalDateTime billDate;
    private List<BillItemDTO> items;
    private Double subtotal;
    private Double discount;
    private Double tax;
    private Double totalAmount;
    private Double amountPaid;
    private Double balanceAmount;
    private Bill.PaymentStatus paymentStatus;
    private Bill.PaymentMethod paymentMethod;
}
