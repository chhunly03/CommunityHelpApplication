package com.communityhelp.config.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiration;

    private Key key;

    /**
     * Initialize Secret Key
     */
    @PostConstruct
    public void init() {

        key = Keys.hmacShaKeyFor(secret.getBytes());
    }

    /**
     * Generate Token
     */
    public String generateToken(String username, String role) {

        return Jwts.builder()

                .setSubject(username)

                .claim("role", role)

                .setIssuedAt(new Date())

                .setExpiration(new Date(System.currentTimeMillis() + expiration))

                .signWith(key, SignatureAlgorithm.HS256)

                .compact();
    }

    /**
     * Extract Username
     */
    public String extractUsername(String token) {

        return extractClaims(token).getSubject();
    }

    /**
     * Extract Role
     */
    public String extractRole(String token) {

        return extractClaims(token).get("role", String.class);
    }

    /**
     * Validate Token
     */
    public boolean validateToken(String token) {

        try {

            extractClaims(token);

            return true;

        } catch (Exception e) {

            return false;
        }
    }

    /**
     * Extract Claims
     */
    private Claims extractClaims(String token) {

        return Jwts.parserBuilder()

                .setSigningKey(key)

                .build()

                .parseClaimsJws(token)

                .getBody();
    }
}