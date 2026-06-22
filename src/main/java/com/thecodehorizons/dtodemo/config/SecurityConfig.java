package com.thecodehorizons.dtodemo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Spring Security configuration for the application.
 *
 * <p>
 * This config keeps password encoding available while allowing all requests
 * so that the application runs without authentication blocking normal behavior.
 */
@Configuration
public class SecurityConfig {

    /**
     * Exposes a {@link PasswordEncoder} bean for password hashing.
     *
     * @return a bcrypt password encoder
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Configures the HTTP security filter chain.
     *
     * <p>
     * CSRF is disabled and frame options are set to {@code sameOrigin} so the
     * H2 console can operate correctly. All requests are permitted.
     *
     * @param http the HTTP security builder
     * @return the built security filter chain
     * @throws Exception if an error occurs while configuring security
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()))
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll());

        return http.build();
    }

}
