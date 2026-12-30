package com.hitecart.deliverysystem.services.impl.security;

import com.hitecart.deliverysystem.config.TokenProperties;
import com.hitecart.deliverysystem.dao.TokenRepository;
import com.hitecart.deliverysystem.dao.UserRepository;
import com.hitecart.deliverysystem.exception.ErrorCodes;
import com.hitecart.deliverysystem.exception.InvalidOperationException;
import com.hitecart.deliverysystem.model.Token;
import com.hitecart.deliverysystem.model.User;
import com.hitecart.deliverysystem.model.enums.TokenPurpose;
import com.hitecart.deliverysystem.services.security.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.Base64;
import java.util.HexFormat;
import java.util.Objects;

/**
 * Handles the lifecycle of single-use account access tokens.
 */
@Service
@RequiredArgsConstructor
public class TokenServiceImpl implements TokenService {

    private static final int TOKEN_SIZE_BYTES = 32;

    private static final String HASH_ALGORITHM = "SHA-256";

    private final TokenRepository tokenRepository;
    private final UserRepository userRepository;
    private final TokenProperties tokenProperties;
    private final SecureRandom secureRandom;
    private final Clock clock;

    /**
     * Generates a new token and invalidates previous tokens
     * associated with the same user and purpose.
     */
    @Override
    @Transactional
    public String generateToken(
            Integer userId,
            TokenPurpose purpose
    ) {
        Objects.requireNonNull(userId, "User ID is required");
        Objects.requireNonNull(purpose, "Token purpose is required");

        User user = userRepository.findByIdForUpdate(userId)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found")
                );

        Instant now = Instant.now(clock);

        revokePreviousTokens(userId, purpose, now);

        String rawToken = generateRawToken();

        String tokenHash = hashToken(rawToken);

        Instant expiresAt = now.plus(resolveDuration(purpose));

        Token token = new Token(
                tokenHash,
                purpose,
                user,
                now,
                expiresAt
        );

        tokenRepository.save(token);

        return rawToken;
    }

    /**
     * Locks the account and consumes a valid token
     * within the caller's transaction.
     */
    @Override
    @Transactional(propagation = Propagation.MANDATORY)
    public User consumeToken(
            String rawToken,
            TokenPurpose purpose
    ) {

        if (rawToken == null
                || rawToken.isBlank()
                || purpose == null) {
            throw invalidToken();
        }

        String tokenHash = hashToken(rawToken);

        Integer userId = tokenRepository
                .findOwnerId(tokenHash, purpose)
                .orElseThrow(this::invalidToken);

        User user = userRepository.findByIdForUpdate(userId)
                .orElseThrow(this::invalidToken);

        Token token = tokenRepository
                .findByTokenHashAndPurpose(tokenHash, purpose)
                .orElseThrow(this::invalidToken);

        Instant now = Instant.now(clock);

        if (!token.isUsable(now)) {
            throw invalidToken();
        }

        token.consume(now);

        return user;
    }
    /**
     * Generates a URL-safe random token.
     *
     * @return the original token value
     */
    private String generateRawToken() {

        byte[] randomBytes = new byte[TOKEN_SIZE_BYTES];

        secureRandom.nextBytes(randomBytes);

        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(randomBytes);
    }

    /**
     * Computes the SHA-256 hash of a token.
     *
     * @param rawToken the original token value
     * @return the hexadecimal token hash
     */
    private String hashToken(String rawToken) {

        try {
            MessageDigest digest =
                    MessageDigest.getInstance(HASH_ALGORITHM);

            byte[] hash = digest.digest(
                    rawToken.getBytes(StandardCharsets.UTF_8)
            );

            return HexFormat.of().formatHex(hash);

        } catch (NoSuchAlgorithmException exception) {
            throw new IllegalStateException(
                    "Token hashing algorithm is unavailable",
                    exception
            );
        }
    }

    /**
     * Resolves the validity period for a token purpose.
     */
    private Duration resolveDuration(TokenPurpose purpose) {

        return switch (purpose) {
            case ACCOUNT_ACTIVATION ->
                    tokenProperties.activationDuration();

            case PASSWORD_RESET ->
                    tokenProperties.passwordResetDuration();
        };
    }

    /**
     * Revokes previously issued tokens for the same operation.
     */
    private void revokePreviousTokens(
            Integer userId,
            TokenPurpose purpose,
            Instant now
    ) {
        tokenRepository
                .findOutstandingTokens(
                        userId,
                        purpose
                )
                .forEach(token -> token.revoke(now));
    }

    /**
     * Creates a generic exception for invalid tokens.
     */
    private InvalidOperationException invalidToken() {

        return new InvalidOperationException(
                "Invalid or expired token",
                ErrorCodes.BAD_TOKEN
        );
    }
}
