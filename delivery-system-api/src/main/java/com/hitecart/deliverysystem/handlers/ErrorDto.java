package com.hitecart.deliverysystem.handlers;

import com.hitecart.deliverysystem.exception.ErrorCodes;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a standardized error response returned by the REST API.
 *
 * <p>This DTO provides a consistent structure for communicating
 * validation errors, business rule violations and technical failures
 * to API consumers.</p>
 *
 * <p>Technical implementation details and sensitive information
 * must not be exposed through this object.</p>
 *
 * @see ErrorCodes
 * @see RestExceptionHandler
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ErrorDto {

    /**
     * HTTP status code associated with the error.
     */
    private Integer httpCode;

    /**
     * Application-specific error code identifying the failure.
     */
    private ErrorCodes errorCodes;

    /**
     * Human-readable description of the error.
     */
    private String msg;

    /**
     * Additional error details, such as individual
     * field validation messages.
     *
     * <p>Defaults to an empty list when no details are supplied.</p>
     */
    @Builder.Default
    private List<String> errors = new ArrayList<>();
}
