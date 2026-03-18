package com.datatable.practice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

public class AuthDto {

    // -------------------- STAFF/MANAGER LOGIN WITH SHOP NAME --------------------
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class StaffLoginRequest {
        @NotBlank(message = "Shop name is required")
        private String shopName;

        @NotBlank(message = "Phone number is required")
        @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
        private String phoneNumber;

        @NotBlank(message = "Password is required")
        private String password;
    }

    // -------------------- ADMIN LOGIN --------------------
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AdminLoginRequest {
        @NotBlank(message = "Username is required")
        private String username;

        @NotBlank(message = "Password is required")
        private String password;
    }

    // -------------------- LOGIN RESPONSE --------------------
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class LoginResponse {
        private String token;
        private String refreshToken;
        private String tokenType = "Bearer";
        private Long userId;
        private String username;
        private String fullName;
        private String email;
        private String phoneNumber;
        private String role;
        private Long shopId;
        private String shopName;
        private LocalDateTime loginTime;
        private LocalDateTime tokenExpiry;
    }

    // -------------------- REGISTRATION REQUESTS --------------------
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AdminRegistrationRequest {
        @NotBlank(message = "Username is required")
        @Size(min = 4, max = 20, message = "Username must be 4-20 characters")
        private String username;

        @NotBlank(message = "Full name is required")
        private String fullName;

        @NotBlank(message = "Password is required")
        @Size(min = 6, message = "Password must be at least 6 characters")
        private String password;

        @NotBlank(message = "Confirm password is required")
        private String confirmPassword;

        @Email(message = "Invalid email format")
        @NotBlank(message = "Email is required")
        private String email;

        @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
        private String phoneNumber;

        @NotBlank(message = "Employee ID is required")
        private String employeeId;

        private String department;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ManagerRegistrationRequest {
        @NotBlank(message = "Full name is required")
        private String fullName;

        @NotBlank(message = "Phone number is required")
        @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
        private String phoneNumber;

        @Email(message = "Invalid email format")
        private String email;

        @NotBlank(message = "Password is required")
        @Size(min = 6, message = "Password must be at least 6 characters")
        private String password;

        @NotBlank(message = "Confirm password is required")
        private String confirmPassword;

        @NotBlank(message = "Shop name is required")
        private String shopName;

        @NotBlank(message = "Employee ID is required")
        private String employeeId;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class StaffRegistrationRequest {
        @NotBlank(message = "Full name is required")
        private String fullName;

        @NotBlank(message = "Phone number is required")
        @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
        private String phoneNumber;

        @Email(message = "Invalid email format")
        private String email;

        @NotBlank(message = "Password is required")
        @Size(min = 6, message = "Password must be at least 6 characters")
        private String password;

        @NotBlank(message = "Confirm password is required")
        private String confirmPassword;

        @NotBlank(message = "Shop name is required")
        private String shopName;

        private String employeeCode;
        private String designation;
    }

    // -------------------- OTP REQUESTS --------------------
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OtpRequest {
        @NotBlank(message = "Phone number is required")
        @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
        private String phoneNumber;

        private String shopName;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class VerifyOtpRequest {
        @NotBlank(message = "Phone number is required")
        private String phoneNumber;

        @NotBlank(message = "OTP is required")
        @Pattern(regexp = "^[0-9]{6}$", message = "OTP must be 6 digits")
        private String otp;

        private String shopName;
    }

    // -------------------- PASSWORD RESET --------------------
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ForgotPasswordRequest {
        @NotBlank(message = "Phone number is required")
        private String phoneNumber;

        private String shopName;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ResetPasswordWithOtpRequest {
        @NotBlank(message = "Phone number is required")
        private String phoneNumber;

        @NotBlank(message = "OTP is required")
        private String otp;

        @NotBlank(message = "New password is required")
        @Size(min = 6, message = "Password must be at least 6 characters")
        private String newPassword;

        @NotBlank(message = "Confirm password is required")
        private String confirmPassword;

        private String shopName;
    }

    // -------------------- CHANGE PASSWORD --------------------
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ChangePasswordRequest {
        @NotBlank(message = "Current password is required")
        private String currentPassword;

        @NotBlank(message = "New password is required")
        @Size(min = 6, message = "Password must be at least 6 characters")
        private String newPassword;

        @NotBlank(message = "Confirm password is required")
        private String confirmPassword;
    }

    // -------------------- API RESPONSE --------------------
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ApiResponse {
        private boolean success;
        private String message;
        private Object data;
    }
}