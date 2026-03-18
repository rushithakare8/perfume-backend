package com.datatable.practice.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WhatsappResponseDto {
    private boolean success;
    private String message;
    private String whatsappMessageId;
    private String recipientPhone;
    private String sentAt;
}