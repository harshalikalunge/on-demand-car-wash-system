package com.example.user_service.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component // Marks this class as a Spring-managed bean
public class JwtUtil {

    // Token expiration time set to 1 hour (in milliseconds)
    private final long EXPIRATION_TIME = 1000 * 60 * 60;

    // Secret key used to sign the JWT using HMAC SHA-256 algorithm
    private final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    /**
     * Generates a JWT token with username and role as claims.
     * @param username the username to include in the token
     * @param role the user's role (e.g., ADMIN, USER)
     * @return a signed JWT token string
     */
    public String generateToken(String username, String role) {
        return Jwts.builder()
                .setSubject(username) // Sets the subject (typically the username)
                .claim("role", "ROLE_" + role) // Adds a custom claim for role with Spring Security prefix
                .setIssuedAt(new Date()) // Sets the issue time to now
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) // Sets expiration time
                .signWith(key) // Signs the token with the secret key
                .compact(); // Builds and returns the token string
    }

    /**
     * Extracts the username (subject) from the JWT token.
     * @param token the JWT token
     * @return the username stored in the token
     */
    public String extractUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key) // Sets the key for verifying the token
                .build()
                .parseClaimsJws(token) // Parses the token
                .getBody()
                .getSubject(); // Retrieves the subject (username)
    }

    /**
     * Extracts the role claim from the JWT token.
     * @param token the JWT token
     * @return the role stored in the token
     */
    public String extractRole(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .get("role", String.class); // Retrieves the "role" claim as a String
    }

    /**
     * Validates the JWT token by checking its signature and expiration.
     * @param token the JWT token
     * @return true if the token is valid, false otherwise
     */
    public boolean validateToken(String token) {
        try {
            // If parsing succeeds, the token is valid
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
            return true;
        } catch (JwtException e) {
            // If any exception occurs (expired, malformed, etc.), the token is invalid
            return false;
        }
    }
}