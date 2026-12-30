package com.hitecart.deliverysystem.event;

import com.hitecart.deliverysystem.model.enums.TokenPurpose;

/**
 * Represents a request to deliver an account access link.
 *
 * @param email the recipient's email address
 * @param rawToken the single-use token
 * @param purpose the intended account operation
 */
public record AccountAccessRequestedEvent(
        String email,
        String rawToken,
        TokenPurpose purpose
) {

    /**
     * Prevents sensitive information from appearing in logs.
     */
    @Override
    public String toString() {
        return "AccountAccessRequestedEvent[purpose=" + purpose + "]";
    }
}
