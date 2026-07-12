package com.comviva.ems.security;

public final class SecurityConstants {

    private SecurityConstants() {
    }

    public static final String[] PUBLIC_URLS = {

            "/api/v1/auth/**",

            "/swagger-ui/**",
            "/swagger-ui.html",
            "/v3/api-docs/**",
            "/v3/api-docs",

            "/actuator/**",

            "/error"
    };

}
