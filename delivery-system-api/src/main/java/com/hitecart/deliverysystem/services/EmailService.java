package com.hitecart.deliverysystem.services;

/**
 * Defines the contract for sending application emails.
 *
 * <p>This service is independent of business-specific
 * operations such as account activation, mission assignment
 * or vehicle maintenance.</p>
 */
public interface EmailService {

    /**
     * Sends a plain-text email to a single recipient.
     *
     * @param recipient the recipient's email address
     * @param subject the email subject
     * @param body the plain-text email content
     */
    void sendText(String recipient, String subject, String body);

    /**
     * Sends an HTML email with a plain-text alternative.
     *
     * @param recipient the recipient's email address
     * @param subject the email subject
     * @param textBody the plain-text fallback content
     * @param htmlBody the HTML content
     */
    void sendHtml(
            String recipient,
            String subject,
            String textBody,
            String htmlBody
    );

}
