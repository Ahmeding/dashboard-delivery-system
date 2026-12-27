package com.hitecart.deliverysystem.services.impl.security;

import com.hitecart.deliverysystem.dao.UserRepository;
import com.hitecart.deliverysystem.event.AccountAccessRequestedEvent;
import com.hitecart.deliverysystem.exception.ErrorCodes;
import com.hitecart.deliverysystem.exception.InvalidOperationException;
import com.hitecart.deliverysystem.model.User;
import com.hitecart.deliverysystem.model.enums.TokenPurpose;
import com.hitecart.deliverysystem.services.security.AccountAccessService;
import com.hitecart.deliverysystem.services.security.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

/**
 * Coordinates account activation and password recovery.
 *
 * <p>Account eligibility, token consumption and credential
 * updates are managed within transactional boundaries.</p>
 */
@Service
@RequiredArgsConstructor
public class AccountAccessServiceImpl
        implements AccountAccessService {

    private static final int MIN_PASSWORD_LENGTH = 15;
    private static final int MAX_PASSWORD_BYTES = 72;

    private final UserRepository userRepository;
    private final TokenService tokenService;
    private final PasswordEncoder passwordEncoder;
    private final ApplicationEventPublisher eventPublisher;

    /**
     * Requests an initial account activation link.
     */
    @Override
    @Transactional
    public void requestActivation(String email) {
        requestAccess(email, TokenPurpose.ACCOUNT_ACTIVATION);
    }

    /**
     * Requests a password reset link.
     */
    @Override
    @Transactional
    public void requestPasswordReset(String email) {
        requestAccess(email, TokenPurpose.PASSWORD_RESET);
    }

    /**
     * Activates an account using a valid activation token.
     */
    @Override
    @Transactional
    public void activateAccount(String token, String password) {
        completeAccess(
                token,
                password,
                TokenPurpose.ACCOUNT_ACTIVATION
        );
    }

    /**
     * Resets the password of an eligible account.
     */
    @Override
    @Transactional
    public void resetPassword(String token, String password) {
        completeAccess(
                token,
                password,
                TokenPurpose.PASSWORD_RESET
        );
    }

    /**
     * Generates and publishes an account access request
     * only when the account is eligible.
     */
    private void requestAccess(
            String email,
            TokenPurpose purpose
    ) {

        if (!StringUtils.hasText(email)) {
            return;
        }

        String normalizedEmail = normalizeEmail(email);

        userRepository.findIdByEmail(normalizedEmail)
                .flatMap(userRepository::findByIdForUpdate)
                .filter(user -> normalizedEmail.equals(user.getEmail()))
                .filter(user -> isEligible(user, purpose))
                .ifPresent(user -> {

                    String rawToken = tokenService.generateToken(
                            user.getId(),
                            purpose
                    );

                    eventPublisher.publishEvent(
                            new AccountAccessRequestedEvent(
                                    user.getEmail(),
                                    rawToken,
                                    purpose
                            )
                    );
                });
    }

    /**
     * Consumes a token and updates the account credentials
     * within the same transaction.
     */
    private void completeAccess(
            String token,
            String password,
            TokenPurpose purpose
    ) {

        validatePassword(password);

        User user = tokenService.consumeToken(token, purpose);

        if (!isEligible(user, purpose)) {
            throw new InvalidOperationException(
                    "Invalid or expired token",
                    ErrorCodes.BAD_TOKEN
            );
        }

        String encodedPassword = passwordEncoder.encode(password);

        switch (purpose) {
            case ACCOUNT_ACTIVATION ->
                    user.activateAccount(encodedPassword);

            case PASSWORD_RESET ->
                    user.resetPassword(encodedPassword);
        }
    }

    /**
     * Evaluates account eligibility for the requested operation.
     */
    private boolean isEligible(
            User user,
            TokenPurpose purpose
    ) {
        return switch (purpose) {
            case ACCOUNT_ACTIVATION ->
                    user.canActivateAccount();

            case PASSWORD_RESET ->
                    user.canResetPassword();
        };
    }

    /**
     * Validates password length before BCrypt encoding.
     */
    private void validatePassword(String password) {

        if (!StringUtils.hasText(password)
                || password.codePointCount(0, password.length())
                < MIN_PASSWORD_LENGTH
                || password.getBytes(StandardCharsets.UTF_8).length
                > MAX_PASSWORD_BYTES) {

            throw new InvalidOperationException(
                    "Password must contain at least 15 characters "
                            + "and must not exceed 72 UTF-8 bytes",
                    ErrorCodes.USER_NOT_VALID
            );
        }
    }

    /**
     * Normalizes an email address for account lookup.
     */
    private String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }
}
