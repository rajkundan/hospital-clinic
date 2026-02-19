package com.rlsf.dto;

import com.rlsf.entity.Bill;
import lombok.Data;

@Data
public class PaymentRequest {
    private Double amountPaid;
    private Bill.PaymentMethod paymentMethod;
}
