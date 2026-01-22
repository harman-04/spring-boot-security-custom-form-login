// Package declaration → groups related classes together.
package com.example.spring_security_form_login;

import org.springframework.boot.SpringApplication;             // Provides a way to launch the Spring Boot application.
import org.springframework.boot.autoconfigure.SpringBootApplication; // Marks this class as the main Spring Boot app.

// @SpringBootApplication → This is a special annotation that combines three important features:
// 1. @Configuration → Allows defining beans and configuration inside this class.
// 2. @EnableAutoConfiguration → Automatically configures Spring Boot based on dependencies (e.g., Web, Security, Thymeleaf).
// 3. @ComponentScan → Automatically scans the package and sub-packages for Spring components (@Controller, @Service, @Repository, etc.).
//
// In short: It tells Spring Boot "This is the main application class, start everything from here."
@SpringBootApplication
public class SpringSecurityFormLoginApplication {

    // main() method → Entry point of the Spring Boot application.
    // When you run this method, Spring Boot starts:
    // - Creates an application context (Spring container).
    // - Configures beans (like your SecurityConfig).
    // - Loads controllers (LoginController).
    // - Starts an embedded server (Tomcat by default).
    // - Applies Spring Security configuration (form login, logout, in-memory user).
    // - Makes your login.html and welcome.html templates available via Thymeleaf.
    public static void main(String[] args) {
        SpringApplication.run(SpringSecurityFormLoginApplication.class, args);
    }
}