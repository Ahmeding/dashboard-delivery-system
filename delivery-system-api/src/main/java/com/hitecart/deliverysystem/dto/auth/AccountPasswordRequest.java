package com.hitecart.deliverysystem.dto.auth;

import jakarta.validation.constraints.NotBlank;

/**
 * Completes account activation or password reset.
 */
public record AccountPasswordRequest(

        @NotBlank(message = "Token is required")
        String token,

        @NotBlank(message = "Password is required")
        String password

) {

    @Override
    public String toString() {
        return "AccountPasswordRequest[REDACTED]";
    }
}
