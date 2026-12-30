package com.hitecart.deliverysystem.event.listener;

import com.hitecart.deliverysystem.config.EmailProperties;
import com.hitecart.deliverysystem.event.AccountAccessRequestedEvent;
import com.hitecart.deliverysystem.services.EmailService;
import com.hitecart.deliverysystem.services.impl.security.EmailTemplateServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.MailException;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import org.springframework.web.util.UriComponentsBuilder;
import com.hitecart.deliverysystem.services.security.EmailTemplateService;

/**
 * Handles account access events after successful
 * database transaction completion.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AccountAccessEventListener {

    private final EmailService emailService;
    private final EmailProperties emailProperties;
    private final EmailTemplateService templates;
    /**
     * Sends the appropriate account access email
     * after the transaction has been committed.
     *
     * @param event the account access request
     */
    @Async("emailExecutor")
    @TransactionalEventListener(
            phase = TransactionPhase.AFTER_COMMIT
    )
    public void handleAccountAccessRequested(
            AccountAccessRequestedEvent event
    ) {

        try {
            switch (event.purpose()) {

                case ACCOUNT_ACTIVATION ->
                        sendActivationEmail(event);

                case PASSWORD_RESET ->
                        sendPasswordResetEmail(event);
            }

            log.info(
                    "Account access email sent successfully. Purpose: {}",
                    event.purpose()
            );

        } catch (MailException ex) {

            log.error(
                    "Account access email delivery failed. Purpose: {}, error: {}",
                    event.purpose(),
                    ex.getClass().getSimpleName()
            );
        }
    }

    /**
     * Sends an initial account activation email.
     */
    private void sendActivationEmail(
            AccountAccessRequestedEvent event
    ) {

        String link = buildLink(
                "activate-account",
                event.rawToken()
        );

        String subject = "Activate your DeliverySystem account";

        String body = """
                Welcome to DeliverySystem,

                Your account is ready for activation.

                Please use the following link to create
                your password and activate your account:

                %s

                This link is personal and can only be used once.

                If you did not request this activation,
                please contact your administrator.

                DeliverySystem Team
                """.formatted(link);
        String html = templates.render(
                subject,
                "Create your password to activate your DeliverySystem account.",
                "Activate account",
                link,
                "This link can only be used once. "
                        + "If you did not expect this invitation, "
                        + "contact your administrator."
        );

        emailService.sendHtml(
                event.email(),
                subject,
                body,
                html
        );
    }

    /**
     * Sends a password reset email.
     */
    private void sendPasswordResetEmail(
            AccountAccessRequestedEvent event
    ) {

        String link = buildLink(
                "reset-password",
                event.rawToken()
        );

        String subject = "Reset your DeliverySystem password";

        String body = """
                Hello,

                We received a request to reset your password.

                Please use the following link to choose
                a new password:

                %s

                This link can only be used once.

                If you did not request a password reset,
                you can safely ignore this email.

                DeliverySystem Team
                """.formatted(link);
        String html = templates.render(
                subject,
                "Choose a new password for your DeliverySystem account.",
                "Reset password",
                link,
                "This link can only be used once. "
                        + "If you did not request a reset, ignore this email."
        );

        emailService.sendHtml(
                event.email(),
                subject,
                body,
                html
        );
    }

    /**
     * Builds a frontend URL containing the token
     * in the URL fragment.
     *
     * @param path the Angular route
     * @param token the single-use token
     * @return the complete frontend URL
     */
    private String buildLink(String path, String token) {

        return UriComponentsBuilder
                .fromUriString(emailProperties.frontendUrl())
                .pathSegment("auth", path)
                .fragment("token={token}")
                .encode()
                .buildAndExpand(token)
                .toUriString();
    }
}
