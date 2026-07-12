package com.comviva.ems.service.impl;

import com.comviva.ems.dto.LoginRequest;
import com.comviva.ems.dto.LoginResponse;
import com.comviva.ems.dto.RegisterRequest;
import com.comviva.ems.entity.Role;
import com.comviva.ems.entity.User;
import com.comviva.ems.enums.RoleType;
import com.comviva.ems.exception.DuplicateResourceException;
import com.comviva.ems.exception.ResourceNotFoundException;
import com.comviva.ems.repository.RoleRepository;
import com.comviva.ems.repository.UserRepository;
import com.comviva.ems.security.JwtService;
import com.comviva.ems.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;

    @Override
    public void register(RegisterRequest request) {

        log.info("Registering user : {}", request.getUsername());

        if (userRepository.existsByUsername(request.getUsername())) {

            throw new DuplicateResourceException(
                    "Username already exists : " + request.getUsername());
        }

        if (userRepository.existsByEmail(request.getEmail())) {

            throw new DuplicateResourceException(
                    "Email already exists : " + request.getEmail());
        }

        Role employeeRole =
                roleRepository.findByName(RoleType.ROLE_EMPLOYEE)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "ROLE_EMPLOYEE not found"));

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .enabled(true)
                .accountNonExpired(true)
                .accountNonLocked(true)
                .credentialsNonExpired(true)
                .roles(Set.of(employeeRole))
                .build();

        userRepository.save(user);

        log.info("User '{}' registered successfully.", request.getUsername());
    }

    /**
     * Login implementation will be added in Part 2.
     */
    @Override
    public LoginResponse login(LoginRequest request) {

        log.info("Authenticating user : {}", request.getUsername());

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        String jwtToken = jwtService.generateToken(userDetails);

        log.info("JWT generated successfully for user : {}", request.getUsername());

        return LoginResponse.builder()
                .accessToken(jwtToken)
                .tokenType("Bearer")
                .expiresIn(3600000L)
                .build();
    }
}
