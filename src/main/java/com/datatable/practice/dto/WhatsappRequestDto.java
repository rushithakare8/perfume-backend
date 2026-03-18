package com.datatable.practice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
//@Builder
@NoArgsConstructor

public class WhatsappRequestDto {
    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Invalid Indian phone number")
    private String phoneNumber;

    private Long orderId;
    private String customMessage;

    @Pattern(regexp = "^(bill|status|notification|custom)$",
            message = "Message type must be bill, status, notification, or custom")
    private String messageType = "bill";
}
