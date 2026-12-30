package com.hitecart.deliverysystem.model;

import com.hitecart.deliverysystem.model.enums.TokenPurpose;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.Objects;

/**
 * Represents a single-use token associated with a user account.
 *
 * <p>Only the token hash is persisted. The original token
 * must never be stored in the database.</p>
 *
 * <p>A token becomes invalid when it expires,
 * is consumed or is revoked.</p>
 */
@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(
        name = "account_action_token",
        indexes = {
                @Index(
                        name = "idx_token_user_purpose",
                        columnList = "user_id, purpose"
                ),
                @Index(
                        name = "idx_token_expiration",
                        columnList = "expires_at"
                )
        }
)
public class Token {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(
            name = "token_hash",
            nullable = false,
            unique = true,
            updatable = false,
            length = 64
    )
    private String tokenHash;

    @Enumerated(EnumType.STRING)
    @Column(
            name = "purpose",
            nullable = false,
            updatable = false,
            length = 30
    )
    private TokenPurpose purpose;

    @Column(
            name = "created_at",
            nullable = false,
            updatable = false
    )
    private Instant createdAt;

    @Column(
            name = "expires_at",
            nullable = false,
            updatable = false
    )
    private Instant expiresAt;

    @Column(name = "used_at")
    private Instant usedAt;

    @Column(name = "revoked_at")
    private Instant revokedAt;

    @Version
    private Long version;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "user_id",
            nullable = false,
            updatable = false
    )
    private User user;

    /**
     * Creates a token with a fixed purpose and validity period.
     *
     * @param tokenHash the hexadecimal SHA-256 token hash
     * @param purpose the intended token operation
     * @param user the associated user
     * @param createdAt the creation timestamp
     * @param expiresAt the expiration timestamp
     */
    public Token(
            String tokenHash,
            TokenPurpose purpose,
            User user,
            Instant createdAt,
            Instant expiresAt
    ) {
        this.tokenHash = Objects.requireNonNull(tokenHash);
        this.purpose = Objects.requireNonNull(purpose);
        this.user = Objects.requireNonNull(user);
        this.createdAt = Objects.requireNonNull(createdAt);
        this.expiresAt = Objects.requireNonNull(expiresAt);

        if (!expiresAt.isAfter(createdAt)) {
            throw new IllegalArgumentException(
                    "Expiration must be after creation"
            );
        }
    }

    /**
     * Checks whether the token has expired.
     *
     * @param now the current timestamp
     * @return true if the token has expired
     */
    public boolean isExpired(Instant now) {
        return !now.isBefore(expiresAt);
    }

    /**
     * Checks whether the token can still be consumed.
     *
     * @param now the current timestamp
     * @return true if the token is usable
     */
    public boolean isUsable(Instant now) {
        return usedAt == null
                && revokedAt == null
                && !isExpired(now);
    }

    /**
     * Marks a valid token as consumed.
     *
     * @param now the consumption timestamp
     * @throws IllegalStateException if the token is invalid
     */
    public void consume(Instant now) {
        if (!isUsable(now)) {
            throw new IllegalStateException(
                    "Token is no longer valid"
            );
        }

        this.usedAt = now;
    }

    /**
     * Revokes an unused token.
     *
     * @param now the revocation timestamp
     */
    public void revoke(Instant now) {
        if (usedAt == null && revokedAt == null) {
            this.revokedAt = now;
        }
    }
}
