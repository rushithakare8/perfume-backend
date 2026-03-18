package com.datatable.practice.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;


@Getter @Setter
public class BillRequestDto {
    private String customerName;
    private String customerNumber;
    private String productName;
    private String productCode;
    private BigDecimal price;
}
