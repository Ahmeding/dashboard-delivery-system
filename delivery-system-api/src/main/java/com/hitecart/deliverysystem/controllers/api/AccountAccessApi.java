package com.hitecart.deliverysystem.controllers.api;

import com.hitecart.deliverysystem.dto.auth.AccountAccessRequest;
import com.hitecart.deliverysystem.dto.auth.AccountPasswordRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping(value = "/auth", consumes = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Account Access", description = "Account activation and password recovery")
public interface AccountAccessApi {

    @Operation(operationId = "requestActivation",summary = "Request an account activation email")
    @PostMapping("/request-activation")
    @ResponseStatus(HttpStatus.ACCEPTED)
    ResponseEntity<Void> requestActivation(@Valid @RequestBody AccountAccessRequest request);

    @Operation(
            operationId = "requestPasswordReset",
            summary = "Request a password reset email"
    )
    @PostMapping("/forgot-password")
    @ResponseStatus(HttpStatus.ACCEPTED)
    ResponseEntity<Void> requestPasswordReset(
            @Valid @RequestBody AccountAccessRequest request
    );

    @Operation(
            operationId = "activateAccount",
            summary = "Activate an account"
    )
    @PostMapping("/activate-account")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    ResponseEntity<Void> activateAccount(
            @Valid @RequestBody AccountPasswordRequest request
    );

    @Operation(
            operationId = "resetPassword",
            summary = "Reset an account password"
    )
    @PostMapping("/reset-password")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    ResponseEntity<Void> resetPassword(
            @Valid @RequestBody AccountPasswordRequest request
    );
}
