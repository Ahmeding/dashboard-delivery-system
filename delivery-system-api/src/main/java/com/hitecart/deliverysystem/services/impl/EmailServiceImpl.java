package com.hitecart.deliverysystem.services.impl;

import com.hitecart.deliverysystem.config.EmailProperties;
import com.hitecart.deliverysystem.services.EmailService;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.MailPreparationException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/**
 * Provides SMTP-based email delivery for plain-text
 * and HTML messages.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;
    private final EmailProperties emailProperties;

    /**
     * Sends a UTF-8 encoded plain-text email.
     */
    @Override
    public void sendText(
            String recipient,
            String subject,
            String body
    ) {
        send(recipient, subject, body, null);
    }

    /**
     * Sends an HTML email with a plain-text alternative.
     */
    @Override
    public void sendHtml(
            String recipient,
            String subject,
            String textBody,
            String htmlBody
    ) {
        Objects.requireNonNull(htmlBody, "HTML body is required");

        send(recipient, subject, textBody, htmlBody);
    }

    /**
     * Creates and sends a MIME email message.
     *
     * @param recipient the recipient's email address
     * @param subject the email subject
     * @param textBody the plain-text content
     * @param htmlBody the optional HTML content
     */
    private void send(
            String recipient,
            String subject,
            String textBody,
            String htmlBody
    ) {

        boolean multipart = htmlBody != null;

        try {
            MimeMessage message = mailSender.createMimeMessage();

            MimeMessageHelper helper = new MimeMessageHelper(
                    message,
                    multipart,
                    StandardCharsets.UTF_8.name()
            );

            helper.setFrom(
                    emailProperties.from(),
                    emailProperties.senderName()
            );

            helper.setTo(recipient);
            helper.setSubject(subject);

            if (multipart) {
                helper.setText(textBody, htmlBody);
            } else {
                helper.setText(textBody);
            }

            long startTime = System.nanoTime();

            mailSender.send(message);

            long durationMs = TimeUnit.NANOSECONDS.toMillis(
                    System.nanoTime() - startTime
            );

            log.info("SMTP email sent in {} ms", durationMs);

        } catch (MessagingException | UnsupportedEncodingException ex) {

            throw new MailPreparationException(
                    "Unable to prepare the email message",
                    ex
            );
        }
    }
}
