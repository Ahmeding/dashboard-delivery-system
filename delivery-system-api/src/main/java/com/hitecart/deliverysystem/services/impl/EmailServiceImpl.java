package com.hitecart.deliverysystem.services.impl;

import com.hitecart.deliverysystem.config.EmailProperties;
import com.hitecart.deliverysystem.services.EmailService;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.MailPreparationException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;

/**
 * Provides SMTP-based email delivery using Spring Mail.
 */
@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;
    private final EmailProperties emailProperties;

    /**
     * Sends a UTF-8 encoded plain-text email.
     *
     * @param recipient the recipient's email address
     * @param subject the email subject
     * @param body the email content
     */
    @Override
    public void sendText(
            String recipient,
            String subject,
            String body
    ) {
        send(recipient, subject, body, false);
    }

    /**
     * Creates and sends a MIME email message.
     *
     * @param recipient the recipient's email address
     * @param subject the email subject
     * @param body the email content
     * @param html whether the content contains HTML
     */
    private void send(
            String recipient,
            String subject,
            String body,
            boolean html
    ) {

        try {
            MimeMessage message = mailSender.createMimeMessage();

            MimeMessageHelper helper = new MimeMessageHelper(
                    message,
                    false,
                    StandardCharsets.UTF_8.name()
            );

            helper.setFrom(
                    emailProperties.from(),
                    emailProperties.senderName()
            );

            helper.setTo(recipient);
            helper.setSubject(subject);
            helper.setText(body, html);

            mailSender.send(message);

        } catch (MessagingException | UnsupportedEncodingException ex) {

            throw new MailPreparationException(
                    "Unable to prepare the email message",
                    ex
            );
        }
    }
}
