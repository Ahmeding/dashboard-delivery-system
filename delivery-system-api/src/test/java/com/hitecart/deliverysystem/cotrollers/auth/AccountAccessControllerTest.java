package com.hitecart.deliverysystem.controllers.auth;

import com.hitecart.deliverysystem.services.security.AccountAccessService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class AccountAccessControllerTest {

    private final AccountAccessService service =
            mock(AccountAccessService.class);

    private final MockMvc mockMvc =
            MockMvcBuilders
                    .standaloneSetup(
                            new AccountAccessController(service)
                    )
                    .build();

    @Test
    void shouldAcceptAccountAccessRequests() throws Exception {

        String json = """
                {
                    "email": "driver@example.com"
                }
                """;

        send("request-activation", json, 202);

        verify(service).requestActivation("driver@example.com");

        send("forgot-password", json, 202);

        verify(service).requestPasswordReset("driver@example.com");
    }

    @Test
    void shouldCompletePasswordOperations() throws Exception {

        String json = """
                {
                    "token": "test-token",
                    "password": "ExamplePassword2026!"
                }
                """;

        send("activate-account", json, 204);

        verify(service).activateAccount(
                "test-token",
                "ExamplePassword2026!"
        );

        send("reset-password", json, 204);

        verify(service).resetPassword(
                "test-token",
                "ExamplePassword2026!"
        );
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "request-activation",
            "forgot-password",
            "activate-account",
            "reset-password"
    })
    void shouldRejectMissingFields(String path) throws Exception {

        send(path, "{}", 400);

        verifyNoInteractions(service);
    }

    private void send(
            String path,
            String json,
            int expectedStatus
    ) throws Exception {

        mockMvc.perform(
                post("/auth/" + path)
                        .contentType("application/json")
                        .content(json)
        ).andExpect(status().is(expectedStatus));
    }
}
