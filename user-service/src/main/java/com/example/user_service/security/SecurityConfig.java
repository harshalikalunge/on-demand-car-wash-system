package com.example.user_service.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.http.HttpMethod;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration // Marks this class as a configuration class for Spring
@RequiredArgsConstructor // Generates constructor for final fields (jwtFilter)
public class SecurityConfig {

    private final JwtFilter jwtFilter; // Custom JWT filter for authentication

    /**
     * Bean for password encoding using BCrypt.
     * Used to securely hash user passwords.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Configures the security filter chain.
     * Sets up authorization rules, disables CSRF, enables CORS,
     * and adds the JWT filter before the default authentication filter.
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable()) // Disable CSRF protection (useful for stateless APIs)
                .cors(c -> {}) // Enable CORS with custom configuration
                .authorizeHttpRequests(auth -> auth
                        // Allow unauthenticated access to auth endpoints and Swagger docs
                        .requestMatchers("/auth/**", "/v3/api-docs/**", "/swagger-ui/**").permitAll()
                        // Allow user registration without authentication
                        .requestMatchers(HttpMethod.POST, "/users").permitAll()
                        // Restrict admin endpoints to users with ROLE_ADMIN
                        .requestMatchers("/admin/**").hasAuthority("ROLE_ADMIN")
                        // Restrict user-related endpoints to specific roles
                        .requestMatchers("/users/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_CUSTOMER", "ROLE_WASHER")
                        // All other requests require authentication
                        .anyRequest().authenticated()
                )
                // Add the JWT filter before Spring's default UsernamePasswordAuthenticationFilter
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build(); // Build and return the configured security filter chain
    }

    /**
     * Configures CORS to allow requests from specific frontend origins.
     * Useful when frontend and backend are hosted on different ports/domains.
     */
    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
        // Allow requests from these frontend origins
        config.addAllowedOrigin("http://localhost:5173");
        config.addAllowedOrigin("http://localhost:5174");
        config.addAllowedOrigin("http://localhost:3000");
        // Allow all headers and methods (GET, POST, etc.)
        config.addAllowedHeader("*");
        config.addAllowedMethod("*");
        // Allow credentials like cookies or authorization headers
        config.setAllowCredentials(true);

        // Apply this configuration to all endpoints
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return new CorsFilter(source); // Return the configured CORS filter
    }
}