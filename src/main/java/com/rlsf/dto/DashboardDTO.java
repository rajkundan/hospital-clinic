package com.rlsf.dto;

import lombok.Data;

@Data
public class DashboardDTO {
    private Long totalPatients;
    private Long todayAppointments;
    private Integer currentQueue;
    private Double todayRevenue;
    private Long pendingPayments;
    private Long todayConsultations;
}
