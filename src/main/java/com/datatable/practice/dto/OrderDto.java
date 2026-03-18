package com.datatable.practice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class OrderDto {

    private Long id;
    private String orderNumber;

    @NotNull(message = "Customer is required")
    private Long customerId;

    private String customerName;
    private String customerPhone;

    @NotNull(message = "Order items are required")
    private List<OrderItemDto> items;

    private String orderDate;

    @NotNull(message = "Subtotal is required")
    @Min(value=0, message = "Subtotal must be positive")
    private BigDecimal subTotal;

    @Min(value = 0, message = "Discount percentage must be positive")
    private BigDecimal discountPercentage;

    private BigDecimal discountAmount;

    @Min(value = 0, message = "Tax percentage must be positive")
    private BigDecimal taxPercentage;

    private BigDecimal taxAmount;

    @NotNull(message = "Grand total is required")
    @Min(value = 0, message = "Grand total must be positive")
    private BigDecimal grandTotal;

    @NotBlank(message = "Payment method is required")
    private String paymentMethod = "CASH";

    private String orderNotes;
    private String orderStatus = "PENDING";

    private String createdAt;
    private String updatedAt;

}
