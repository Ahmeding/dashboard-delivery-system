package com.hitecart.deliverysystem.services.impl.security;

import com.hitecart.deliverysystem.dao.UserRepository;
import com.hitecart.deliverysystem.dto.JwtAuthenticationResponse;
import com.hitecart.deliverysystem.dto.RefreshTokenRequest;
import com.hitecart.deliverysystem.dto.SigninRequest;
import com.hitecart.deliverysystem.dto.SignupRequest;
import com.hitecart.deliverysystem.exception.ErrorCodes;
import com.hitecart.deliverysystem.exception.InvalidEntityException;
import com.hitecart.deliverysystem.exception.InvalidOperationException;
import com.hitecart.deliverysystem.mapper.UserMapper;
import com.hitecart.deliverysystem.model.User;
import com.hitecart.deliverysystem.dao.RoleRepository;
import com.hitecart.deliverysystem.services.security.AuthentificationService;
import com.hitecart.deliverysystem.services.security.JwtService;
import com.hitecart.deliverysystem.validator.SignupRequestValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.*;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;


@Service
@RequiredArgsConstructor
@Slf4j
public class AuthentificationServiceImpl implements AuthentificationService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final RoleRepository roleRepository;
    private final AuthenticationManager authenticationManager;
    private final UserMapper userMapper;


    /**
     * Authenticates a user and generates access and refresh tokens.
     *
     * @param signinRequest the credentials supplied by the user
     * @return the generated authentication tokens
     * @throws BadCredentialsException if the credentials are invalid
     * @throws DisabledException if the account is disabled
     * @throws LockedException if the account is locked
     */
    @Override
    public JwtAuthenticationResponse signin(
            SigninRequest signinRequest) {

        var existingUser = userRepository
                .findByEmail(signinRequest.getEmail())
                .orElseThrow(() ->
                        new BadCredentialsException(
                                "Invalid email or password"
                        )
                );

        validateAccountStatus(existingUser);

        var auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        signinRequest.getEmail(),
                        signinRequest.getPassword()
                )
        );

        var claims = new HashMap<String, Object>();

        var user = (User) auth.getPrincipal();

        claims.put("fullName", user.fullName());

        JwtAuthenticationResponse jwtAuthenticationResponse =
                new JwtAuthenticationResponse();

        var jwt = jwtService.generateToken(claims, user);

        var refreshToken = jwtService.generateRefreshToken(
                new HashMap<>(),
                user
        );

        jwtAuthenticationResponse.setAccess_token(jwt);
        jwtAuthenticationResponse.setRefresh_token(refreshToken);

        return jwtAuthenticationResponse;
    }
    @Override
    public JwtAuthenticationResponse refreshToken(RefreshTokenRequest refreshTokenRequest) {

        String userEmail= jwtService.extractUsername(refreshTokenRequest.getToken());
        User user = userRepository.findByEmail(userEmail).orElseThrow();
        var claims = new HashMap<String, Object>();

        if(jwtService.isTokenValid(refreshTokenRequest.getToken(), user)){
            claims.put("fullName", user.fullName());
            var jwt= jwtService.generateToken(claims, user);
            JwtAuthenticationResponse jwtAuthenticationResponse = new JwtAuthenticationResponse();
            jwtAuthenticationResponse.setAccess_token(jwt);
            jwtAuthenticationResponse.setRefresh_token(refreshTokenRequest.getToken());
            return jwtAuthenticationResponse;
        }
        return null;
    }



    private void checkDto(SignupRequest signupRequest, String logMsg,String exceptionMsg ) {
        List<String> errors = SignupRequestValidator.validate(signupRequest);
        if (!errors.isEmpty()) {
            log.error(logMsg, signupRequest);
            throw new InvalidEntityException(exceptionMsg, ErrorCodes.USER_NOT_VALID, errors);

        }
    }


    /**
     * Validates whether a user account is allowed to authenticate.
     *
     * <p>Authentication is rejected when the account is disabled
     * or locked.</p>
     *
     * <p>The specific rejection reason is represented internally
     * by a Spring Security exception. The REST exception handler
     * converts it into a generic authentication failure response.</p>
     *
     * @param user the user account to validate
     * @throws DisabledException if the account is disabled
     * @throws LockedException if the account is locked
     */
    private void validateAccountStatus(User user) {

        if (!user.isEnabled()) {
            throw new DisabledException(
                    "Account is disabled"
            );
        }

        if (user.isAccountLocked()) {
            throw new LockedException(
                    "Account is locked"
            );
        }
    }
}
