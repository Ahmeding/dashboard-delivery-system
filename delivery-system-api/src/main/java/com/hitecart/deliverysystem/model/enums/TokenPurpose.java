package com.hitecart.deliverysystem.model.enums;

/**
 * Defines the business purpose of an account access token.
 *
 * <p>Each token is restricted to a single operation
 * and cannot be reused for another purpose.</p>
 */
public enum TokenPurpose {

    /**
     * Allows a user to activate an account
     * and define the initial password.
     */
    ACCOUNT_ACTIVATION,

    /**
     * Allows an existing user to reset
     * a forgotten password.
     */
    PASSWORD_RESET
}
