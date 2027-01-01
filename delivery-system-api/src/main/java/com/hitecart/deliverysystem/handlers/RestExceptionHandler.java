package com.hitecart.deliverysystem.handlers;

import com.hitecart.deliverysystem.exception.*;

import lombok.extern.slf4j.Slf4j;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.core.AuthenticationException;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import org.springframework.web.servlet.mvc.method.annotation
        .ResponseEntityExceptionHandler;

import java.util.List;
import java.util.Objects;

/**
 * Centralizes exception handling for REST controllers.
 *
 * <p>This class converts supported application exceptions into
 * standardized HTTP responses using {@link ErrorDto}.</p>
 *
 * <p>It handles business validation failures, missing resources,
 * authentication failures and application-specific database errors.</p>
 *
 * <p>Unexpected technical details must remain internal and must
 * never be included in public error responses.</p>
 *
 * @see ErrorDto
 * @see ErrorCodes
 */
@Slf4j
@RestControllerAdvice
public class RestExceptionHandler
        extends ResponseEntityExceptionHandler {

    /**
     * Handles requests for resources that do not exist.
     *
     * <p>Preserves the domain-specific error code when available.
     * Otherwise, a generic entity-not-found code is returned.</p>
     *
     * @param exception the exception describing the missing resource
     * @return an HTTP 404 response containing the error details
     */
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorDto> handleEntityNotFound(
            EntityNotFoundException exception) {

        return buildErrorResponse(
                HttpStatus.NOT_FOUND,
                Objects.requireNonNullElse(
                        exception.getErrorCodes(),
                        ErrorCodes.ENTITY_NOT_FOUND
                ),
                exception.getMessage(),
                List.of()
        );
    }

    /**
     * Handles expired authentication tokens raised during
     * REST controller processing.
     *
     * <p>Token failures originating from the Spring Security
     * filter chain may require a dedicated authentication
     * entry point.</p>
     *
     * @param exception the expired token exception
     * @return an HTTP 401 response indicating token expiration
     */
    @ExceptionHandler(TokenExpiredException.class)
    public ResponseEntity<ErrorDto> handleTokenExpired(
            TokenExpiredException exception) {

        return buildErrorResponse(
                HttpStatus.UNAUTHORIZED,
                ErrorCodes.TOKEN_EXPIRED,
                "Authentication token has expired.",
                List.of("Please sign in again.")
        );
    }

    /**
     * Handles attempts to register a driving license number
     * that is already associated with another driver.
     *
     * @param exception the duplicate driving license exception
     * @return an HTTP 409 response describing the conflict
     */
    @ExceptionHandler(DuplicateDrivingLicenseException.class)
    public ResponseEntity<ErrorDto> handleDuplicateDrivingLicense(
            DuplicateDrivingLicenseException exception) {

        return buildErrorResponse(
                HttpStatus.CONFLICT,
                ErrorCodes.DUPLICATE_DRIVING_LICENSE_EXCEPTION,
                "Driving license already exists.",
                List.of(
                        "The driving license number must be unique."
                )
        );
    }

    /**
     * Handles application-specific database operation failures.
     *
     * <p>The original exception is logged for internal diagnostic
     * purposes. Database implementation details are excluded from
     * the public response.</p>
     *
     * @param exception the database operation exception
     * @return a generic HTTP 500 response
     */
    @ExceptionHandler(SQLHandlerException.class)
    public ResponseEntity<ErrorDto> handleSqlException(
            SQLHandlerException exception) {

        log.error("Database operation failed", exception);

        return buildErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                ErrorCodes.DATABASE_ERROR,
                "An internal server error occurred.",
                List.of()
        );
    }

    /**
     * Handles entities that fail application-level validation.
     *
     * <p>Individual validation messages are preserved to allow
     * API consumers to identify and correct invalid fields.</p>
     *
     * @param exception the entity validation exception
     * @return an HTTP 400 response containing validation details
     */
    @ExceptionHandler(InvalidEntityException.class)
    public ResponseEntity<ErrorDto> handleInvalidEntity(
            InvalidEntityException exception) {

        return buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                Objects.requireNonNullElse(
                        exception.getErrorCodes(),
                        ErrorCodes.INVALID_ENTITY
                ),
                exception.getMessage(),
                exception.getErrors()
        );
    }

    /**
     * Handles operations rejected by application business rules.
     *
     * <p>A domain-specific error code is preserved when supplied
     * by the exception.</p>
     *
     * @param exception the rejected business operation exception
     * @return an HTTP 400 response describing the rejection
     */
    @ExceptionHandler(InvalidOperationException.class)
    public ResponseEntity<ErrorDto> handleInvalidOperation(
            InvalidOperationException exception) {

        return buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                Objects.requireNonNullElse(
                        exception.getErrorCodes(),
                        ErrorCodes.INVALID_OPERATION
                ),
                exception.getMessage(),
                exception.getErrors()
        );
    }

    /**
     * Handles authentication failures caused by invalid credentials,
     * disabled accounts or locked accounts.
     *
     * <p>A consistent public response is returned for all supported
     * authentication failures to avoid disclosing account existence
     * or account status.</p>
     *
     * @param exception the authentication failure
     * @return an HTTP 401 response with a generic error message
     */
    @ExceptionHandler({
            BadCredentialsException.class,
            DisabledException.class,
            LockedException.class
    })
    public ResponseEntity<ErrorDto> handleAuthenticationFailure(
            AuthenticationException exception) {

        return buildErrorResponse(
                HttpStatus.UNAUTHORIZED,
                ErrorCodes.BAD_CREDENTIALS,
                "Invalid email or password",
                List.of(
                        "Please check your email and password."
                )
        );
    }

    /**
     * Handles requests containing missing mandatory fields.
     *
     * <p>Additional validation details are included when available.</p>
     *
     * @param exception the missing required field exception
     * @return an HTTP 400 response describing the missing fields
     */
    @ExceptionHandler(RequiredFieldException.class)
    public ResponseEntity<ErrorDto> handleRequiredField(
            RequiredFieldException exception) {

        return buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                Objects.requireNonNullElse(
                        exception.getErrorCode(),
                        ErrorCodes.REQUIRED_FIELD
                ),
                exception.getMessage(),
                exception.getErrors()
        );
    }

    /**
     * Builds a standardized HTTP error response.
     *
     * <p>This method centralizes the construction of error responses
     * and ensures that the list of additional errors is never null.</p>
     *
     * @param status    the HTTP response status
     * @param errorCode the application-specific error code
     * @param message   the public error message
     * @param errors    optional additional error details
     * @return a response containing the standardized error DTO
     */
    private ResponseEntity<ErrorDto> buildErrorResponse(
            HttpStatus status,
            ErrorCodes errorCode,
            String message,
            List<String> errors) {

        ErrorDto errorDto = ErrorDto.builder()
                .httpCode(status.value())
                .errorCodes(errorCode)
                .msg(message)
                .errors(errors != null ? errors : List.of())
                .build();

        return ResponseEntity.status(status).body(errorDto);
    }
}
