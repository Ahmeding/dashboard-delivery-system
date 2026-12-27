package com.hitecart.deliverysystem.services.security;

import com.hitecart.deliverysystem.model.User;
import com.hitecart.deliverysystem.model.enums.TokenPurpose;

/**
 * Manages single-use account access tokens.
 */
public interface TokenService {

    /**
     * Generates a token and revokes previous tokens
     * associated with the same user and purpose.
     *
     * @param userId the user identifier
     * @param purpose the intended token purpose
     * @return the raw token to deliver to the user
     */
    String generateToken(
            Integer userId,
            TokenPurpose purpose
    );

    /**
     * Validates and consumes a single-use token.
     *
     * @param rawToken the token received from the user
     * @param purpose the expected token purpose
     * @return the associated user
     */
    User consumeToken(
            String rawToken,
            TokenPurpose purpose
    );
}
