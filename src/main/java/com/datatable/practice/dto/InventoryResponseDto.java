package com.datatable.practice.dto;

import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
public class InventoryResponseDto {

    private String productCode;
    private String productName;
    private String brand;
    private List<VarientStockDto> variants;
}