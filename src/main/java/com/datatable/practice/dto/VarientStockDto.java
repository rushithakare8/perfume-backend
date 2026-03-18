package com.datatable.practice.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class VarientStockDto {
    private String variantCode;
    private Integer sizeMl;
    private BigDecimal price;
    private Integer quantity;
    private boolean lowStock;
}
