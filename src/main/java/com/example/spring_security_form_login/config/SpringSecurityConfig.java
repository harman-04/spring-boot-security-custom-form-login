// Package declaration → groups related classes together.
package com.example.spring_security_form_login.config;

import org.springframework.context.annotation.Bean;                  // @Bean → Registers a method as a Spring bean.
import org.springframework.context.annotation.Configuration;       // @Configuration → Marks this class as a Spring configuration class.
import org.springframework.security.config.annotation.web.builders.HttpSecurity; // Used to configure HTTP security (authentication, authorization).
import org.springframework.security.core.userdetails.User;         // Represents a user in Spring Security.
import org.springframework.security.core.userdetails.UserDetails;  // Interface describing user information (username, password, roles).
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; // Password encoder using BCrypt hashing algorithm.
import org.springframework.security.crypto.password.PasswordEncoder; // Interface for password encoding.
import org.springframework.security.provisioning.InMemoryUserDetailsManager; // Stores users in memory (not in a database).
import org.springframework.security.web.SecurityFilterChain;        // Defines the security filter chain for HTTP requests.

// @Configuration → Marks this class as a Spring configuration class.
// Spring Boot will automatically load it at startup.
@Configuration
public class SpringSecurityConfig {

    // ================================
    // Security Filter Chain
    // ================================
    // Defines how HTTP requests are secured.
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Authorization rules:
                // - Allow everyone to access "/login" (permitAll).
                // - Require authentication for all other requests.
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/login").permitAll()
                        .anyRequest().authenticated()
                )

                // Form-based login configuration:
                // - loginPage("/login") → Custom login page at /login (instead of default Spring Security login).
                // - defaultSuccessUrl("/welcome", true) → After successful login, redirect to /welcome.
                //   The 'true' flag forces redirection to /welcome every time (not just the first login).
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/welcome", true)
                )

                // Logout configuration:
                // - logoutSuccessUrl("/login?logout") → After logout, redirect to /login with a query parameter.
                // - permitAll() → Anyone can access logout functionality.
                .logout(logout -> logout
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                );

        // Build and return the security filter chain.
        return http.build();
    }

    // ================================
    // Password Encoder
    // ================================
    // Defines how passwords are encoded.
    // BCryptPasswordEncoder → Secure hashing algorithm for storing passwords.
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // ================================
    // UserDetailsService (In-Memory)
    // ================================
    // Defines a user store in memory (not connected to a database).
    @Bean
    public InMemoryUserDetailsManager userDetailsService(PasswordEncoder encoder) {
        // Create a single user with:
        // Username: "geek"
        // Password: "pass123" (encoded with BCrypt)
        // Role: "USER"
        UserDetails user = User.builder()
                .username("geek")
                .password(encoder.encode("pass123"))
                .roles("USER")
                .build();

        // Store the user in an in-memory user details manager.
        return new InMemoryUserDetailsManager(user);
    }
}