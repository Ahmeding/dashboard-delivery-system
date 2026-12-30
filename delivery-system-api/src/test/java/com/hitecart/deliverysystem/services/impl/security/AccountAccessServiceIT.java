package com.hitecart.deliverysystem.services.impl.security;

import com.hitecart.deliverysystem.config.TokenConfig;
import com.hitecart.deliverysystem.dao.TokenRepository;
import com.hitecart.deliverysystem.dao.UserRepository;
import com.hitecart.deliverysystem.model.Token;
import com.hitecart.deliverysystem.model.User;
import com.hitecart.deliverysystem.model.enums.TokenPurpose;
import com.hitecart.deliverysystem.services.security.AccountAccessService;
import com.hitecart.deliverysystem.services.security.TokenService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import com.hitecart.deliverysystem.exception.ErrorCodes;
import com.hitecart.deliverysystem.exception.InvalidOperationException;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;
import jakarta.persistence.EntityManager;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest(properties = {
        "application.token.activation-duration=24h",
        "application.token.password-reset-duration=30m",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
@ActiveProfiles("test")
@Import({
        TokenConfig.class,
        TokenServiceImpl.class,
        AccountAccessServiceImpl.class,
        AccountAccessServiceIT.TestConfig.class
})
class AccountAccessServiceIT {

    @Autowired
    private AccountAccessService accountAccessService;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TokenRepository tokenRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EntityManager entityManager;


    private static final Instant NOW =
            Instant.parse("2026-12-28T10:00:00Z");

    private static final String VALID_PASSWORD =
            "StrongPassword2026!";

    @MockBean
    private Clock clock;

    @BeforeEach
    void setUp() {
        when(clock.instant()).thenReturn(NOW);
    }

    /**
     * Verifies that an invalid token is rejected
     * with the expected business error.
     */
    private void assertInvalidToken(Runnable operation) {

        assertThatThrownBy(operation::run)
                .isInstanceOfSatisfying(
                        InvalidOperationException.class,
                        exception ->
                                assertThat(exception.getErrorCodes())
                                        .isEqualTo(ErrorCodes.BAD_TOKEN)
                );
    }

    @Test
    void shouldRejectAlreadyConsumedToken() {

        // Given
        User user = createPendingUser();

        String token = tokenService.generateToken(
                user.getId(),
                TokenPurpose.ACCOUNT_ACTIVATION
        );

        accountAccessService.activateAccount(
                token,
                VALID_PASSWORD
        );

        entityManager.flush();
        entityManager.clear();

        // When / Then
        assertInvalidToken(() ->
                tokenService.consumeToken(
                        token,
                        TokenPurpose.ACCOUNT_ACTIVATION
                )
        );
    }
    @Test
    void shouldRejectExpiredToken() {

        // Given
        User user = createPendingUser();

        String token = tokenService.generateToken(
                user.getId(),
                TokenPurpose.ACCOUNT_ACTIVATION
        );

        when(clock.instant()).thenReturn(
                NOW.plus(Duration.ofHours(24))
        );

        // When / Then
        assertInvalidToken(() ->
                accountAccessService.activateAccount(
                        token,
                        VALID_PASSWORD
                )
        );

        assertThat(user.isEnabled()).isFalse();
        assertThat(user.getPassword()).isNull();
    }

    @Test
    void shouldRejectPreviousTokenAfterGeneratingNewOne() {

        // Given
        User user = createPendingUser();

        String firstToken = tokenService.generateToken(
                user.getId(),
                TokenPurpose.ACCOUNT_ACTIVATION
        );

        String secondToken = tokenService.generateToken(
                user.getId(),
                TokenPurpose.ACCOUNT_ACTIVATION
        );

        entityManager.flush();
        entityManager.clear();

        // Then
        assertThat(secondToken).isNotEqualTo(firstToken);

        assertInvalidToken(() ->
                accountAccessService.activateAccount(
                        firstToken,
                        VALID_PASSWORD
                )
        );
    }


    @Test
    void shouldRejectTokenWithWrongPurpose() {

        // Given
        User user = createPendingUser();

        String token = tokenService.generateToken(
                user.getId(),
                TokenPurpose.ACCOUNT_ACTIVATION
        );

        // When / Then
        assertInvalidToken(() ->
                tokenService.consumeToken(
                        token,
                        TokenPurpose.PASSWORD_RESET
                )
        );

        assertThat(user.isEnabled()).isFalse();
        assertThat(user.getPassword()).isNull();
    }


    @Test
    void shouldRejectWeakPasswordWithoutConsumingToken() {

        // Given
        User user = createPendingUser();

        String token = tokenService.generateToken(
                user.getId(),
                TokenPurpose.ACCOUNT_ACTIVATION
        );

        // When / Then
        assertThatThrownBy(() ->
                accountAccessService.activateAccount(
                        token,
                        "short"
                )
        ).isInstanceOfSatisfying(
                InvalidOperationException.class,
                exception ->
                        assertThat(exception.getErrorCodes())
                                .isEqualTo(ErrorCodes.USER_NOT_VALID)
        );

        assertThat(user.isEnabled()).isFalse();
        assertThat(user.getPassword()).isNull();

        assertThat(tokenRepository.findOutstandingTokens(
                user.getId(),
                TokenPurpose.ACCOUNT_ACTIVATION
        )).hasSize(1);
    }

    @Test
    void shouldResetPasswordWithValidToken() {

        // Given
        User user = createPendingUser();

        String activationToken = tokenService.generateToken(
                user.getId(),
                TokenPurpose.ACCOUNT_ACTIVATION
        );

        accountAccessService.activateAccount(
                activationToken,
                VALID_PASSWORD
        );

        String resetToken = tokenService.generateToken(
                user.getId(),
                TokenPurpose.PASSWORD_RESET
        );

        String newPassword = "NewStrongPassword2027!";

        // When
        accountAccessService.resetPassword(
                resetToken,
                newPassword
        );

        entityManager.flush();
        entityManager.clear();

        // Then
        User updatedUser = userRepository
                .findById(user.getId())
                .orElseThrow();

        assertThat(updatedUser.isEnabled()).isTrue();

        assertThat(updatedUser.isActivationPending())
                .isFalse();

        assertThat(passwordEncoder.matches(
                newPassword,
                updatedUser.getPassword()
        )).isTrue();

        assertThat(passwordEncoder.matches(
                VALID_PASSWORD,
                updatedUser.getPassword()
        )).isFalse();
    }

    @Test
    void shouldActivateAccountWithValidToken() {

        // Given
        User user = createPendingUser();

        String rawToken = tokenService.generateToken(
                user.getId(),
                TokenPurpose.ACCOUNT_ACTIVATION
        );

        String password = "StrongPassword2026!";

        // When
        accountAccessService.activateAccount(
                rawToken,
                password
        );

        entityManager.flush();
        entityManager.clear();

        // Then
        User activatedUser = userRepository
                .findById(user.getId())
                .orElseThrow();

        assertThat(activatedUser.isEnabled()).isTrue();

        assertThat(activatedUser.isActivationPending())
                .isFalse();

        assertThat(activatedUser.isAccountLocked())
                .isFalse();

        assertThat(activatedUser.getPassword())
                .isNotNull()
                .isNotEqualTo(password);

        assertThat(passwordEncoder.matches(
                password,
                activatedUser.getPassword()
        )).isTrue();

        assertThat(tokenRepository.findAll())
                .filteredOn(token ->
                        token.getUser().getId().equals(user.getId()))
                .singleElement()
                .satisfies(token -> {
                    assertThat(token.getUsedAt()).isNotNull();
                    assertThat(token.getRevokedAt()).isNull();
                    assertThat(token.getTokenHash())
                            .isNotEqualTo(rawToken);
                });
    }

    /**
     * Creates a user awaiting initial account activation.
     */
    private User createPendingUser() {

        User user = new User();

        user.setFirstname("Ahmed");
        user.setLastname("Test");
        user.setEmail(
                "driver-" + UUID.randomUUID()
                        + "@deliverysystem.test"
        );

        user.initializePendingAccount();

        return userRepository.saveAndFlush(user);
    }

    @TestConfiguration
    static class TestConfig {

        @Bean
        PasswordEncoder passwordEncoder() {
            return new BCryptPasswordEncoder();
        }

        @Bean
        AuditorAware<Integer> auditorAware() {
            return () -> Optional.of(1);
        }
    }
}
