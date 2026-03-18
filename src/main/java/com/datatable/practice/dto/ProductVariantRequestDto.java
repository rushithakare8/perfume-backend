package com.datatable.practice.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductVariantRequestDto {

    private Integer sizeMl;      // 30 / 60 / 100
    private BigDecimal price;
    private Integer quantity;
}
