package com.example.user_service.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil; // Utility class to handle JWT operations
    private static final Logger logger = LoggerFactory.getLogger(JwtFilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        // Extract the Authorization header from the request
        String header = request.getHeader("Authorization");

        // Check if the header is present and starts with "Bearer "
        if (header != null && header.startsWith("Bearer ")) {
            // Remove "Bearer " prefix to get the actual token
            String token = header.substring(7);

            // Validate the token using JwtUtil
            if (jwtUtil.validateToken(token)) {
                // Extract username and role from the token
                String username = jwtUtil.extractUsername(token);
                String role = jwtUtil.extractRole(token);

                logger.debug("JWT extracted role: {}", role);

                // Create an authentication token with the extracted details
                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(
                                username, // Principal (username)
                                null,     // Credentials (not needed here)
                                Collections.singletonList(new SimpleGrantedAuthority(role)) // Authorities
                        );

                // Attach additional request details (like IP, session info)
                auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // Set the authentication in the SecurityContext
                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }

        // Continue the filter chain (pass the request to the next filter)
        filterChain.doFilter(request, response);
    }
}