package com.hitecart.deliverysystem.config;

import com.hitecart.deliverysystem.event.AccountAccessRequestedEvent;
import com.hitecart.deliverysystem.model.enums.TokenPurpose;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionTemplate;

/**
 * Publishes a development-only account activation event
 * to verify transactional email delivery.
 */
@Component
@Profile("dev")
@RequiredArgsConstructor
@ConditionalOnProperty(
        prefix = "application.email",
        name = "test-enabled",
        havingValue = "true"
)
public class EmailTestRunner implements CommandLineRunner {

    private final ApplicationEventPublisher eventPublisher;
    private final TransactionTemplate transactionTemplate;

    @Override
    public void run(String... args) {

        transactionTemplate.executeWithoutResult(status -> {

            eventPublisher.publishEvent(
                    new AccountAccessRequestedEvent(
                            "driver@example.test",
                            "development-test-token",
                            TokenPurpose.ACCOUNT_ACTIVATION
                    )
            );
            //status.setRollbackOnly();
        });
    }
}
