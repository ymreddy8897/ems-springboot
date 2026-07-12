package com.comviva.ems.controller;


import com.comviva.ems.dto.LoginRequest;
import com.comviva.ems.dto.LoginResponse;
import com.comviva.ems.dto.RegisterRequest;
import com.comviva.ems.payload.ApiResponse;
import com.comviva.ems.service.AuthenticationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
@Tag(
        name = "Authentication API",
        description = "Authentication and Authorization APIs"
)
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    /**
     * Register User
     */
    @Operation(
            summary = "Register User",
            description = "Register a new user in the system."
    )

    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "201",
                    description = "User registered successfully"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Validation failed"
            )
    })

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<Void>> register(
            @Valid @RequestBody RegisterRequest request) {

        log.info("Received registration request for username: {}",
                request.getUsername());

        authenticationService.register(request);

        log.info("User '{}' registered successfully.",
                request.getUsername());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<Void>builder()
                        .success(true)
                        .message("User registered successfully.")
                        .data(null)
                        .build());
    }

    /**
     * Login User
     */
    @Operation(
            summary = "User Login",
            description = "Authenticate user and generate JWT token."
    )

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(
            @Valid @RequestBody LoginRequest request) {

        log.info("Login request received for username: {}",
                request.getUsername());

        LoginResponse response =
                authenticationService.login(request);

        log.info("JWT generated successfully for user: {}",
                request.getUsername());

        return ResponseEntity.ok(
                ApiResponse.<LoginResponse>builder()
                        .success(true)
                        .message("Login successful.")
                        .data(response)
                        .build()
        );
    }
}
