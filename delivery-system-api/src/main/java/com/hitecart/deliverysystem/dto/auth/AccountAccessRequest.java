package com.hitecart.deliverysystem.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Requests an account activation or password reset link.
 */
public record AccountAccessRequest(

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email address")
        String email

) {
}
