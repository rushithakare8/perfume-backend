package com.datatable.practice.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;


@Getter
@Setter
public class ProductRequestDto {

    private String productCode;
    private String productName;
    private String brand;

    private List<ProductVariantRequestDto> varients;

}
