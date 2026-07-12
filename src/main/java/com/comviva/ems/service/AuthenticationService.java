package com.comviva.ems.service;

import com.comviva.ems.dto.LoginRequest;
import com.comviva.ems.dto.LoginResponse;
import com.comviva.ems.dto.RegisterRequest;

public interface AuthenticationService {
    /**
     * Register new user.
     *
     * @param request registration request
     */
    void register(RegisterRequest request);

    /**
     * Authenticate user.
     *
     * @param request login request
     * @return JWT response
     */
    LoginResponse login(LoginRequest request);

}
