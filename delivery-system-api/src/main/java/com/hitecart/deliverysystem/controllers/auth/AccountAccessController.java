package com.hitecart.deliverysystem.controllers.auth;

import com.hitecart.deliverysystem.controllers.api.AccountAccessApi;
import com.hitecart.deliverysystem.dto.auth.AccountAccessRequest;
import com.hitecart.deliverysystem.dto.auth.AccountPasswordRequest;
import com.hitecart.deliverysystem.services.security.AccountAccessService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AccountAccessController implements AccountAccessApi {

    private final AccountAccessService accountAccessService;

    @Override
    public ResponseEntity<Void> requestActivation(
            AccountAccessRequest request
    ) {

        accountAccessService.requestActivation(request.email());

        return ResponseEntity.accepted().build();
    }

    @Override
    public ResponseEntity<Void> requestPasswordReset(
            AccountAccessRequest request
    ) {

        accountAccessService.requestPasswordReset(request.email());

        return ResponseEntity.accepted().build();
    }

    @Override
    public ResponseEntity<Void> activateAccount(
            AccountPasswordRequest request
    ) {

        accountAccessService.activateAccount(
                request.token(),
                request.password()
        );

        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<Void> resetPassword(
            AccountPasswordRequest request
    ) {

        accountAccessService.resetPassword(
                request.token(),
                request.password()
        );

        return ResponseEntity.noContent().build();
    }
}
