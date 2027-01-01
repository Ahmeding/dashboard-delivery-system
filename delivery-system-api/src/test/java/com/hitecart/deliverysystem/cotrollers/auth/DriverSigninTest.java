package com.hitecart.deliverysystem.cotrollers.auth;

import com.hitecart.deliverysystem.controllers.auth.AuthenticationController;
import com.hitecart.deliverysystem.dao.RoleRepository;
import com.hitecart.deliverysystem.dao.UserRepository;
import com.hitecart.deliverysystem.handlers.RestExceptionHandler;
import com.hitecart.deliverysystem.mapper.UserMapper;
import com.hitecart.deliverysystem.model.Driver;
import com.hitecart.deliverysystem.services.impl.security.AuthentificationServiceImpl;
import com.hitecart.deliverysystem.services.security.JwtService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MockMvcBuilder;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

public class DriverSigninTest {

    private final UserRepository userRepository = mock(UserRepository.class);
    private final JwtService jwtService= mock(JwtService.class);
    private final AuthenticationManager authenticationManager = mock(AuthenticationManager.class);
    private MockMvc mockMvc;

   @BeforeEach
   void setUp(){
       var authentificationService= new AuthentificationServiceImpl(
               userRepository,
               jwtService,
               mock(RoleRepository.class),
               authenticationManager,
               mock(UserMapper.class)
       );

       mockMvc = MockMvcBuilders.standaloneSetup(
               new AuthenticationController(authentificationService)
       ).setControllerAdvice(new RestExceptionHandler()).build();


   }

    /**
     * Verifies that a driver cannot authenticate before
     * completing account activation.
     *
     * <p>The API must return a generic authentication failure
     * without exposing the account activation status.</p>
     *
     * <p>The authentication manager and JWT service must not
     * be invoked for a disabled account.</p>
     *
     * @throws Exception if the simulated HTTP request fails
     */
   @Test
   void shouldRejectSigingBeforeDriverActivation() throws Exception{
       //Given
       String email = "driver@example.com";
       Driver driver = new Driver();
       driver.initializePendingAccount();

       when(userRepository.findByEmail(email))
               .thenReturn(Optional.of(driver));
       //WHEN
        mockMvc.perform(
                post("/auth/signin")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "email": "driver@example.com",
                                    "password": "TestPassword2027!"
                                }
                          """)
        )
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.httpCode").value(401))
                .andExpect(jsonPath("$.errorCodes")
                        .value("BAD_CREDENTIALS"))
                .andExpect(jsonPath("$.msg")
                        .value("Invalid email or password"))
                .andExpect(jsonPath("$.access_token").doesNotExist())
                .andExpect(jsonPath("$.refresh_token").doesNotExist());

        verify(userRepository).findByEmail(email);
        verifyNoInteractions(authenticationManager,jwtService);

            //THEN


   }
}
