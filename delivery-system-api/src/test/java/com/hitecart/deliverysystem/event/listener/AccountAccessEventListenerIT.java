package com.hitecart.deliverysystem.event.listener;

import com.fasterxml.jackson.databind.JsonNode;
import com.hitecart.deliverysystem.config.AsyncConfig;
import com.hitecart.deliverysystem.config.EmailProperties;
import com.hitecart.deliverysystem.event.AccountAccessRequestedEvent;
import com.hitecart.deliverysystem.model.enums.TokenPurpose;
import com.hitecart.deliverysystem.services.impl.EmailServiceImpl;
import com.hitecart.deliverysystem.services.impl.security.EmailTemplateServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.client.RestTemplate;
import com.hitecart.deliverysystem.services.security.EmailTemplateService;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;
import java.time.Duration;
import java.util.Properties;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.awaitility.Awaitility.await;

@SpringJUnitConfig(AccountAccessEventListenerIT.TestConfig.class)
class AccountAccessEventListenerIT {

    private static final String MAILPIT_API_URL =
            "http://localhost:8025/api/v1";

    private static final String FRONTEND_URL =
            "http://localhost:4200";

    private static final Duration EMAIL_TIMEOUT =
            Duration.ofSeconds(10);

    private static final Duration POLL_INTERVAL =
            Duration.ofMillis(300);

    private static final Duration NO_EMAIL_DURATION =
            Duration.ofSeconds(3);

    @Autowired
    private ApplicationEventPublisher eventPublisher;

    @Autowired
    private PlatformTransactionManager transactionManager;

    private final RestTemplate restTemplate = new RestTemplate();

    /**
     * Verifies that an activation email is delivered
     * with the expected link after transaction commit.
     */
    @Test
    void shouldSendActivationEmailAfterTransactionCommit() {

        // Given
        AccountAccessRequestedEvent event =
                createEvent(TokenPurpose.ACCOUNT_ACTIVATION);

        // When
        publishAndCommit(event);

        // Then
        JsonNode email = awaitEmail(event.email());

        assertThat(email.path("Subject").asText())
                .isEqualTo("Activate your DeliverySystem account");

        assertThat(email.path("Text").asText())
                .contains(FRONTEND_URL
                        + "/auth/activate-account#token="
                        + event.rawToken())
                .doesNotContain("/reset-password");

        assertThat(email.path("HTML").asText())
                .contains("Activate account")
                .contains("href=\"" + FRONTEND_URL
                        + "/auth/activate-account#token="
                        + event.rawToken() + "\"")
                .doesNotContain(
                        "/reset-password",
                        "${",
                        "th:href=",
                        "th:text="
                );
    }

    /**
     * Verifies that no activation email is delivered
     * when the transaction is rolled back.
     */
    @Test
    void shouldNotSendActivationEmailWhenTransactionRollsBack() {

        // Given
        AccountAccessRequestedEvent event =
                createEvent(TokenPurpose.ACCOUNT_ACTIVATION);

        // When
        publishAndRollback(event);

        // Then
        assertNoEmailReceived(event.email());
    }


    /**
     * Verifies that a password reset email is delivered
     * with the expected link after transaction commit.
     */
    @Test
    void shouldSendPasswordResetEmailAfterTransactionCommit() {

        // Given
        AccountAccessRequestedEvent event =
                createEvent(TokenPurpose.PASSWORD_RESET);

        // When
        publishAndCommit(event);

        // Then
        JsonNode email = awaitEmail(event.email());

        assertThat(email.path("Subject").asText())
                .isEqualTo("Reset your DeliverySystem password");

        assertThat(email.path("Text").asText())
                .contains(FRONTEND_URL
                        + "/auth/reset-password#token="
                        + event.rawToken())
                .doesNotContain("/activate-account");

        assertThat(email.path("HTML").asText())
                .contains("Reset password")
                .contains("href=\"" + FRONTEND_URL
                        + "/auth/reset-password#token="
                        + event.rawToken() + "\"")
                .doesNotContain(
                        "/activate-account",
                        "${",
                        "th:href=",
                        "th:text="
                );
    }

    /**
     * Creates an account access event with unique test data.
     */
    private AccountAccessRequestedEvent createEvent(
            TokenPurpose purpose
    ) {
        return new AccountAccessRequestedEvent(
                "driver-" + UUID.randomUUID() + "@deliverysystem.test",
                UUID.randomUUID().toString(),
                purpose
        );
    }

    /**
     * Publishes an event within a committed transaction.
     */
    private void publishAndCommit(
            AccountAccessRequestedEvent event
    ) {
        new TransactionTemplate(transactionManager)
                .executeWithoutResult(status ->
                        eventPublisher.publishEvent(event)
                );
    }

    /**
     * Publishes an event within a rolled-back transaction.
     */
    private void publishAndRollback(
            AccountAccessRequestedEvent event
    ) {
        new TransactionTemplate(transactionManager)
                .executeWithoutResult(status -> {

                    eventPublisher.publishEvent(event);

                    status.setRollbackOnly();
                });
    }

    /**
     * Searches Mailpit for messages sent to a recipient.
     */
    private JsonNode searchEmails(String recipient) {

        JsonNode response = restTemplate.getForObject(
                MAILPIT_API_URL + "/search?query={query}",
                JsonNode.class,
                "to:" + recipient
        );

        assertThat(response)
                .as("Mailpit search response")
                .isNotNull();

        JsonNode messages = response.path("messages");

        assertThat(messages.isArray())
                .as("Mailpit messages array")
                .isTrue();

        return messages;
    }


    /**
     * Retrieves the complete email from Mailpit.
     */
    private JsonNode getEmailById(String messageId) {

        assertThat(messageId)
                .as("Mailpit message ID")
                .isNotBlank();

        JsonNode email = restTemplate.getForObject(
                MAILPIT_API_URL + "/message/{id}",
                JsonNode.class,
                messageId
        );

        assertThat(email)
                .as("Mailpit email content")
                .isNotNull();

        return email;
    }


    /**
     * Waits until exactly one email is visible for the recipient.
     */
    private JsonNode awaitEmail(String recipient) {

        JsonNode messages = await()
                .alias("Email delivery to " + recipient)
                .atMost(EMAIL_TIMEOUT)
                .pollInterval(POLL_INTERVAL)
                .until(
                        () -> searchEmails(recipient),
                        result -> result.size() == 1
                );

        String messageId = messages.get(0)
                .path("ID")
                .asText();

        return getEmailById(messageId);
    }


    /**
     * Verifies that no email is received
     * during the observation period.
     */
    private void assertNoEmailReceived(String recipient) {

        await()
                .alias("No email delivery to " + recipient)
                .during(NO_EMAIL_DURATION)
                .atMost(Duration.ofSeconds(5))
                .pollInterval(POLL_INTERVAL)
                .untilAsserted(() -> {

                    JsonNode messages = searchEmails(recipient);

                    assertThat(messages.size())
                            .as("Number of emails after rollback")
                            .isZero();
                });
    }

    @Configuration
    @EnableTransactionManagement
    @Import({
            AsyncConfig.class,
            AccountAccessEventListener.class,
            EmailServiceImpl.class,
            EmailTemplateServiceImpl.class
    })
    static class TestConfig {


        @Bean
        SpringTemplateEngine templateEngine() {

            ClassLoaderTemplateResolver resolver =
                    new ClassLoaderTemplateResolver();

            resolver.setPrefix("templates/");
            resolver.setSuffix(".html");
            resolver.setCharacterEncoding("UTF-8");

            SpringTemplateEngine engine =
                    new SpringTemplateEngine();

            engine.setTemplateResolver(resolver);

            return engine;
        }



        @Bean
        PlatformTransactionManager transactionManager() {

            DriverManagerDataSource dataSource =
                    new DriverManagerDataSource(
                            "jdbc:h2:mem:emailtest;DB_CLOSE_DELAY=-1",
                            "sa",
                            ""
                    );

            return new DataSourceTransactionManager(dataSource);
        }

        @Bean
        JavaMailSender mailSender() {

            JavaMailSenderImpl sender = new JavaMailSenderImpl();

            sender.setHost("127.0.0.1");
            sender.setPort(1025);

            Properties properties = sender.getJavaMailProperties();

            properties.setProperty("mail.smtp.localhost", "localhost");
            properties.setProperty("mail.smtp.connectiontimeout", "3000");
            properties.setProperty("mail.smtp.timeout", "5000");
            properties.setProperty("mail.smtp.writetimeout", "5000");
            properties.setProperty("mail.host", "localhost");
            properties.setProperty("mail.from", "no-reply@deliverysystem.test");

            return sender;
        }

        @Bean
        EmailProperties emailProperties() {

            return new EmailProperties(
                    "no-reply@deliverysystem.test",
                    "DeliverySystem",
                    FRONTEND_URL
            );
        }
    }
}
