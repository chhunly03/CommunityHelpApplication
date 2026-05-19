package com.communityhelp.config.security;

import com.communityhelp.config.jwt.JwtFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    /**
     * Password Encoder
     */
    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }

    /**
     * Authentication Manager
     */
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration
    ) throws Exception {

        return configuration.getAuthenticationManager();
    }

    /**
     * Main Security Configuration
     */
    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http
    ) throws Exception {

        http

                /**
                 * Disable CSRF
                 */
                .csrf(csrf -> csrf.disable())

                /**
                 * Stateless Session
                 */
                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )

                /**
                 * Authorization Rules
                 */
                .authorizeHttpRequests(auth -> auth

                        /**
                         * Public APIs
                         */
                        .requestMatchers(

                                "/api/auth/login",
                                "/api/auth/register",
                                "/api/auth/verify-otp",
                                "/api/auth/resend-otp",
                                "/api/auth/forgot-password",
                                "/api/auth/reset-password",

                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs/**",

                                "/uploads/**",

                                "/ws/**"

                        ).permitAll()

                        /**
                         * Protected Auth APIs
                         */
                        .requestMatchers("/api/auth/me").authenticated()

                        /**
                         * Public GET APIs
                         */
                        .requestMatchers(HttpMethod.GET, "/api/help-request/all", "/api/help-request/*").permitAll()

                        /**
                         * Admin APIs
                         */
                        .requestMatchers("/api/admin/**").hasAuthority("ADMIN")

                        /**
                         * Volunteer APIs
                         */
                        .requestMatchers("/api/volunteer/**").hasAnyAuthority("VOLUNTEER", "ADMIN")

                        /**
                         * Emergency APIs
                         */
                        .requestMatchers("/api/help-request/**").authenticated()

                        /**
                         * All Other APIs
                         */
                        .anyRequest()
                        .authenticated()
                )

                /**
                 * JWT Filter
                 */
                .addFilterBefore(
                        jwtFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }
}