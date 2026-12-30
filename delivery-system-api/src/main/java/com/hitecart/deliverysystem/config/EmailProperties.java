package com.hitecart.deliverysystem.config;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

/**
 * Defines application-specific email settings.
 *
 * @param from the sender's email address
 * @param senderName the display name of the sender
 * @param frontendUrl the public frontend application URL
 */
@Validated
@ConfigurationProperties(prefix = "application.email")
public record EmailProperties(

        @NotBlank
        @Email
        String from,

        @NotBlank
        String senderName,

        @NotBlank
        String frontendUrl

) {
}
