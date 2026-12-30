package com.hitecart.deliverysystem.dao;

import com.hitecart.deliverysystem.model.Token;
import com.hitecart.deliverysystem.model.enums.TokenPurpose;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Provides persistence operations for account access tokens.
 */
@Repository
public interface TokenRepository extends JpaRepository<Token, Integer> {

    /**
     * Retrieves a token by its hash and intended purpose.
     *
     * @param tokenHash the hashed token value
     * @param purpose the expected token purpose
     * @return the matching token, if present
     */
    Optional<Token> findByTokenHashAndPurpose(
            String tokenHash,
            TokenPurpose purpose
    );

    /**
     * Retrieves unused and unrevoked tokens for a user.
     *
     * @param userId the user identifier
     * @param purpose the token purpose
     * @return outstanding tokens
     */
    @Query("""
        SELECT t
        FROM Token t
        WHERE t.user.id = :userId
          AND t.purpose = :purpose
          AND t.usedAt IS NULL
          AND t.revokedAt IS NULL
        """)
    List<Token> findOutstandingTokens(
            @Param("userId") Integer userId,
            @Param("purpose") TokenPurpose purpose
    );


    /**
     * Retrieves the owner identifier for a token
     * without loading the token entity.
     */
    @Query("""
        SELECT t.user.id
        FROM Token t
        WHERE t.tokenHash = :tokenHash
          AND t.purpose = :purpose
        """)
    Optional<Integer> findOwnerId(
            @Param("tokenHash") String tokenHash,
            @Param("purpose") TokenPurpose purpose
    );
}
