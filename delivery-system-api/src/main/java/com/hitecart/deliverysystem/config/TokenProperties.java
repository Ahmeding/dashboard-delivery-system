package com.hitecart.deliverysystem.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

/**
 * Defines expiration settings for account access tokens.
 *
 * @param activationDuration validity period for activation tokens
 * @param passwordResetDuration validity period for password reset tokens
 */
@ConfigurationProperties(prefix = "application.token")
public record TokenProperties(
        Duration activationDuration,
        Duration passwordResetDuration
) {

    public TokenProperties {
        validateDuration(activationDuration, "activationDuration");
        validateDuration(passwordResetDuration, "passwordResetDuration");
    }

    private static void validateDuration(
            Duration duration,
            String propertyName
    ) {
        if (duration == null ||
                duration.isZero() ||
                duration.isNegative()) {

            throw new IllegalArgumentException(
                    propertyName + " must be a positive duration"
            );
        }
    }
}
