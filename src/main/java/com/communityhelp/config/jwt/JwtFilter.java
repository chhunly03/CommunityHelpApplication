package com.communityhelp.config.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String authorizationHeader = request.getHeader("Authorization");

        /**
         * No Authorization Header
         */
        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {

            filterChain.doFilter(request, response);

            return;
        }

        try {

            /**
             * Extract Token
             */
            String token = authorizationHeader.substring(7);

            /**
             * Validate Token
             */
            if (!jwtUtil.validateToken(token)) {

                filterChain.doFilter(request, response);

                return;
            }

            /**
             * Extract User Info
             */
            String username = jwtUtil.extractUsername(token);

            String role = jwtUtil.extractRole(token);

            /**
             * Create Authentication Object
             */
            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(

                            username,

                            null,

                            Collections.singletonList(new SimpleGrantedAuthority(role))
                    );

            /**
             * Save Into Security Context
             */
            SecurityContextHolder.getContext().setAuthentication(authentication);

        } catch (Exception e) {

            e.printStackTrace();
        }

        filterChain.doFilter(request, response);
    }
}