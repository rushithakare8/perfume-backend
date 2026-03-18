package com.datatable.practice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderItemDto {

    private Long id;

    private Long productVariantId;

    @NotBlank(message = "Product name is required")
    private String productName;

    @NotNull(message = "Size is required")
    @Min(value = 1, message = "Size must be positive")
    private Integer sizeMl;

    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer quantity;

    @NotNull(message = "Price is required")
    @Min(value = 0, message = "Price must be positive")
    private Double price;

    @NotNull(message = "Total price is required")
    @Min(value = 0, message = "Total price must be positive")
    private Double totalPrice;
}
