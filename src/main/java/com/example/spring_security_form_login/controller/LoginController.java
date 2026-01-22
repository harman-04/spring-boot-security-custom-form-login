// Package declaration → groups related classes together.
package com.example.spring_security_form_login.controller;

import org.springframework.stereotype.Controller;   // @Controller → Marks this class as a Spring MVC controller (returns views, not JSON).
import org.springframework.web.bind.annotation.GetMapping; // @GetMapping → Maps HTTP GET requests to methods.

// @Controller → Unlike @RestController, this annotation is used when you want to return a view (HTML page).
// It tells Spring MVC: "This class will handle web requests and return view names."
@Controller
public class LoginController {

    // ================================
    // Endpoint: GET /login
    // ================================
    // @GetMapping("/login") → Maps HTTP GET requests to this method.
    // Example: GET http://localhost:8080/login
    //
    // Purpose:
    // - Displays the custom login page.
    // - The return value "login" refers to a view template (e.g., login.html in src/main/resources/templates).
    // - Spring Security is configured to use this page for authentication.
    @GetMapping("/login")
    public String login() {
        return "login"; // Returns the "login.html" view.
    }

    // ================================
    // Endpoint: GET /welcome
    // ================================
    // @GetMapping("/welcome") → Maps HTTP GET requests to this method.
    // Example: GET http://localhost:8080/welcome
    //
    // Purpose:
    // - Displays the welcome page after successful login.
    // - The return value "welcome" refers to a view template (e.g., welcome.html in src/main/resources/templates).
    // - In your SecurityConfig, defaultSuccessUrl("/welcome", true) ensures users are redirected here after login.
    @GetMapping("/welcome")
    public String welcome() {
        return "welcome"; // Returns the "welcome.html" view.
    }
}