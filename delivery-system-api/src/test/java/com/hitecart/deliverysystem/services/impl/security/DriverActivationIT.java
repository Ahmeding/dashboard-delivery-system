package com.hitecart.deliverysystem.services.impl.security;

import com.hitecart.deliverysystem.config.TokenConfig;
import com.hitecart.deliverysystem.dao.RoleRepository;
import com.hitecart.deliverysystem.dao.UserRepository;
import com.hitecart.deliverysystem.dto.SigninRequest;
import com.hitecart.deliverysystem.dto.address.AddressRequest;
import com.hitecart.deliverysystem.dto.driver.DriverRequest;
import com.hitecart.deliverysystem.event.AccountAccessRequestedEvent;
import com.hitecart.deliverysystem.mapper.AuditNameMapper;
import com.hitecart.deliverysystem.mapper.DriverMapperImpl;
import com.hitecart.deliverysystem.mapper.UserMapper;
import com.hitecart.deliverysystem.model.Driver;
import com.hitecart.deliverysystem.model.Role;
import com.hitecart.deliverysystem.model.enums.DriverExperience;
import com.hitecart.deliverysystem.model.enums.DrivingLicenseType;
import com.hitecart.deliverysystem.model.enums.RoleType;
import com.hitecart.deliverysystem.model.enums.TokenPurpose;
import com.hitecart.deliverysystem.services.DriverService;
import com.hitecart.deliverysystem.services.impl.AuditServiceImpl;
import com.hitecart.deliverysystem.services.impl.DriverServiceImpl;
import com.hitecart.deliverysystem.services.security.AccountAccessService;
import com.hitecart.deliverysystem.services.security.JwtService;
import com.hitecart.deliverysystem.services.security.JwtServiceImpl;
import com.hitecart.deliverysystem.services.security.UserDetailsServiceImpl;
import jakarta.persistence.EntityManager;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.event.ApplicationEvents;
import org.springframework.test.context.event.RecordApplicationEvents;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

/**
 * Integration tests for the driver account activation workflow.
 *
 * <p>Verifies that a newly created driver can activate their account
 * without changing their operational status or assigned roles.</p>
 *
 * <p>Account activation and operational authorization are independent
 * business processes. Activating an account must never automatically
 * grant permission to perform delivery missions.</p>
 *
 * <p>The test covers driver creation, activation request publication,
 * token-based account activation and password verification.</p>
 */
@DataJpaTest(properties = {
        "application.token.activation-duration=24h",
        "application.token.password-reset-duration=30m",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "jwt.secret=b25seS1mb3ItbG9jYWwtdGVzdHMtbm90LWZvci1wcm9k"
})
@ActiveProfiles("test")
@RecordApplicationEvents
@Import({
        TokenConfig.class,
        TokenServiceImpl.class,
        AccountAccessServiceImpl.class,
        DriverServiceImpl.class,
        DriverMapperImpl.class,
        AuditNameMapper.class,
        AuditServiceImpl.class,
        JwtServiceImpl.class,
        AccountAccessServiceIT.TestConfig.class
})
class DriverActivationIT {

    @Autowired
    private DriverService drivers;

    @Autowired
    private RoleRepository roles;

    @Autowired
    private AccountAccessService access;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private EntityManager em;

    @Autowired
    private ApplicationEvents events;


    @Autowired
    private UserRepository userRepository;
    @Autowired
    private JwtServiceImpl jwtService;
    /**
     * Verifies that activating a driver account enables authentication
     * while preserving the driver's inactive operational status.
     *
     * <p>The activation process must also preserve the assigned driver
     * role and store the password in its encoded form.</p>
     */
    @Test
    void shouldActivateDriverAccountWithoutChangingOperationalStatus() {

        // ==========================================================
        // GIVEN — A newly created driver awaiting account activation
        // ==========================================================

        // Initialize the role required by the driver creation service.
        roles.saveAndFlush(
                Role.builder()
                        .name(RoleType.ROLE_DRIVER)
                        .build()
        );

        String email = "chauffeur@deliverysystem.test";
        String password = "Test-Activation-2026!";

        // Create the driver through the actual business service.
        Integer id = drivers.save(
                new DriverRequest(
                        null,
                        "Camille",
                        "Test",
                        "+33600000000",
                        email,
                        LocalDate.of(1990, 5, 12),

                        new AddressRequest(
                                "1 rue Test",
                                null,
                                "Paris",
                                "75001",
                                "FR"
                        ),

                        "123456789012",
                        DrivingLicenseType.B,
                        "000000000000000",
                        "FR00000000000000000000000",
                        DriverExperience.INTERMEDIATE,

                        List.of(),
                        List.of(),
                        List.of()
                )
        );

        // Reload the driver to verify the persisted initial state.
        Driver pending = reload(id);

        assertThat(pending.isEnabled()).isFalse();
        assertThat(pending.isActivationPending()).isTrue();
        assertThat(pending.isOperationalActive()).isFalse();
        assertThat(pending.getPassword()).isNull();

        // Driver creation must not automatically trigger an activation request.
        assertThat(
                events.stream(AccountAccessRequestedEvent.class)
        ).isEmpty();

        // ==========================================================
        // WHEN — The driver requests account activation
        // ==========================================================

        access.requestActivation(email);

        // Retrieve all account access events published during the test.
        var requests = events
                .stream(AccountAccessRequestedEvent.class)
                .toList();

        // Exactly one activation request must be published.
        assertThat(requests).hasSize(1);

        var request = requests.get(0);

        // Verify the recipient and the intended token purpose.
        assertThat(request.email())
                .isEqualTo(email);

        assertThat(request.purpose())
                .isEqualTo(TokenPurpose.ACCOUNT_ACTIVATION);

        // Activate the account using the generated token.
        access.activateAccount(
                request.rawToken(),
                password
        );

        // ==========================================================
        // THEN — The account is activated without operational changes
        // ==========================================================

        Driver activated = reload(id);

        // Verify the account state after activation.
        assertThat(activated.isEnabled()).isTrue();
        assertThat(activated.isActivationPending()).isFalse();
        assertThat(activated.isAccountLocked()).isFalse();

        // Account activation must not grant operational authorization.
        assertThat(activated.isOperationalActive()).isFalse();

        // Verify that the stored password matches the chosen password.
        assertThat(
                encoder.matches(
                        password,
                        activated.getPassword()
                )
        ).isTrue();

        // Account activation must preserve the assigned driver role.
        assertThat(activated.getRoles())
                .extracting(Role::getName)
                .containsExactly(RoleType.ROLE_DRIVER);

        // ==========================================================
// WHEN — The activated driver signs in
// ==========================================================

        var authenticationService = createAuthenticationService();

        var signinRequest = SigninRequest.builder()
                .email(email)
                .password(password)
                .build();

        var response = authenticationService.signin(signinRequest);

// ==========================================================
// THEN — Authentication tokens are generated
// ==========================================================

        assertThat(response).isNotNull();

        assertThat(response.getAccess_token())
                .isNotBlank();

        assertThat(response.getRefresh_token())
                .isNotBlank();

// Verify the access token against the activated driver.
        String accessToken = response.getAccess_token();

        assertThat(jwtService.isTokenValid(accessToken, activated))
                .isTrue();

// Verify the authenticated identity.
        assertThat(jwtService.extractUsername(accessToken))
                .isEqualTo(email);

// Verify the role contained in the signed JWT.
        List<?> tokenRoles = jwtService.extractClaim(
                accessToken,
                claims -> claims.get("roles", List.class)
        );

        assertThat(tokenRoles)
                .isEqualTo(List.of(RoleType.ROLE_DRIVER.name()));

// Authentication must preserve the operational status.
        assertThat(reload(id).isOperationalActive())
                .isFalse();
    }

    /**
     * Flushes pending changes to the database, clears the persistence
     * context and reloads the driver by its identifier.
     *
     * <p>This prevents assertions from relying on an entity already
     * managed by the current persistence context.</p>
     *
     * @param id the unique identifier of the driver
     * @return the reloaded driver, or {@code null} if no driver exists
     */
    private Driver reload(Integer id) {
        em.flush();
        em.clear();

        return em.find(Driver.class, id);
    }

    /**
     * Creates an authentication service using the test database,
     * the real password encoder and the JWT implementation.
     */
    private AuthentificationServiceImpl createAuthenticationService() {

        // Load users from the test database.
        var userDetailsService =
                new UserDetailsServiceImpl(userRepository);

        // Configure authentication with the real password encoder.
        var provider = new DaoAuthenticationProvider();

        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(encoder);

        // Delegate authentication to the configured provider.
        var authenticationManager =
                new ProviderManager(provider);

        return new AuthentificationServiceImpl(
                userRepository,
                jwtService,
                roles,
                authenticationManager,
                mock(UserMapper.class)
        );
    }
}
