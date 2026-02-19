package com.rlsf.dto;

import lombok.Data;

@Data
public class BillItemDTO {
    private Long id;
    private String itemName;
    private String itemType;
    private String description;
    private Integer quantity;
    private Double unitPrice;
    private Double discount;
    private Double totalPrice;
}
