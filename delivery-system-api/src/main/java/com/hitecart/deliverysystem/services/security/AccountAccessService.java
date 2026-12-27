package com.hitecart.deliverysystem.services.security;

/**
 * Manages account activation and password recovery.
 */
public interface AccountAccessService {

    /**
     * Requests an initial account activation link.
     *
     * @param email the user's email address
     */
    void requestActivation(String email);

    /**
     * Requests a password reset link.
     *
     * @param email the user's email address
     */
    void requestPasswordReset(String email);

    /**
     * Activates an account using a valid activation token.
     *
     * @param token the activation token
     * @param password the initial password
     */
    void activateAccount(String token, String password);

    /**
     * Resets a password using a valid reset token.
     *
     * @param token the password reset token
     * @param password the new password
     */
    void resetPassword(String token, String password);
}
