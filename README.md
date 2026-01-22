#  Spring Security: Custom Form Login & Thymeleaf Integration

## Project Overview
In a real-world application, you rarely use the "gray" default login page provided by Spring Security. This project shows how to take full control of the user's authentication journey—from a custom login screen to a protected welcome page.



---

##  Technical Concepts

### 1. Custom Login Configuration
In `SpringSecurityConfig.java`, we explicitly tell Spring not to use the default UI:
- **`.loginPage("/login")`**: Directs unauthenticated users to our custom controller path.
- **`.permitAll()`**: Crucial step—everyone must be able to see the login page, even if they aren't logged in yet!
- **`.defaultSuccessUrl("/welcome", true)`**: Ensures that once a user logs in, they are always greeted by the welcome dashboard.

### 2. Handling Authentication States
The `login.html` template uses Thymeleaf logic to show contextual messages:
* **`param.error`**: If the user enters wrong credentials, Spring redirects back to `/login?error`. We catch this to show a red error message.
* **`param.logout`**: After logging out, users are sent to `/login?logout`. We use this to confirm their session has ended safely.

### 3. The Logout Mechanism
Modern security requires `POST` requests for logouts to prevent "logout CSRF" attacks.
- In `welcome.html`, the logout is wrapped in a `<form>` with `method="post"`. Spring Security automatically handles this request, clears the session, and invalidates the cookies.



---

##  Component Reference

### `LoginController.java`
A simple `@Controller` (not `@RestController`!) that maps internal paths to HTML files. It doesn't need to handle any "POST" logic because Spring Security's filters intercept those automatically.

### `login.html` & `welcome.html`
These are your View components. They use `th:action="@{/login}"` which is intelligent—it automatically handles the context path of your application and ensures the CSRF token is included in the form hidden fields.

### `SecurityFilterChain`
This bean acts as the "Gatekeeper." It is configured to protect every single URL (`.anyRequest().authenticated()`) *except* for the login page itself.

---
## Key Concept Explained Simply
- **SecurityFilterChain:** Defines how requests are secured.
- **requestMatchers("/login").permitAll():** Allows public access to the login page.
- **anyRequest().authenticated():** All other endpoints require login.
- **formLogin():** Enables form-based login with a custom login page (/login).
- **defaultSuccessUrl("/welcome", true):** Redirects to /welcome after login.
- **logout():** Configures logout behavior → redirects to /login?logout.
- **PasswordEncoder (BCrypt):** Hashes passwords securely before storing/validating.
- **InMemoryUserDetailsManager:** Stores users in memory (good for demos, not production).


**@Controller vs @RestController:**
- **@Controller** → returns views (HTML pages).
- **@RestController** → returns data (JSON/text).
- **login():** Returns "login" → Spring looks for login.html in src/main/resources/templates.
- **welcome():** Returns "welcome" → Spring looks for welcome.html.

**Integration with SecurityConfig:**
- **loginPage("/login")** → Uses this controller’s /login endpoint for authentication.
- **defaultSuccessUrl("/welcome", true)** → Redirects to /welcome after successful login.


**Thymeleaf Integration:**
- **th:action="@{/login}"** → Automatically resolves to /login.
- **th:action="@{/logout}"** → Automatically resolves to /logout.
- Spring Security intercepts this POST request and logs the user out.

**Spring Security intercepts this POST request and performs authentication.**

**Error Handling:**
- If login fails, Spring Security redirects back to /login?error.
- **th:if="${param.error}"** → Displays the red error message.
- Logout Handling:
- If user logs out, Spring Security redirects to /login?logout.
- **th:if="${param.logout}"** → Displays the blue logout message.
- Field Names:
- Must be exactly username and password.
- Spring Security looks for these fields when processing login requests.

**Logout Flow:**
- When the user clicks the Here button, a POST request is sent to /logout.
- **Spring Security handles logout** → clears authentication, invalidates session.
- Redirects to **/login?logout** (configured in SpringSecurityConfig).
- On the login page, the logout message (You have been logged out successfully.) is displayed.
- Why POST for Logout:
- Spring Security requires **logout via POST** (not GET) for security reasons.
- Prevents accidental logouts from simple link clicks or malicious GET requests.

---

## Username Password Priority
Spring Security has a specific order of priority when looking for users:

**Java Configuration (The "Pro" Way):** If Spring finds a @Bean of type UserDetailsService in your code, it assumes you want full control. It uses your code and ignores the properties file entirely.

**Application Properties (The "Quick" Way):** If no Java bean is found, Spring looks for spring.security.user.name in your properties. This is only meant for very small, simple demos.
- eg.
    ```properties
    #spring.security.user.username=user
    #spring.security.user.password=pass
    ```

**Default (The "Fallback" Way):** If neither is found, Spring generates a random password and prints it to your console at startup.
##  Execution Flow

1. **Access Control**: You try to visit `http://localhost:8080/welcome`.
2. **Redirect**: Spring sees you aren't logged in and sends you to `/login`.
3. **Authentication**: You enter `geek` / `pass123`.
4. **Validation**: Spring Security checks the `InMemoryUserDetailsManager`, verifies the BCrypt hash, and creates a Session.
5. **Success**: You are redirected to `/welcome`.
6. **Logout**: Clicking the button sends a POST to `/logout`, destroying the session.

---

##  How to Test

1. **Run**: Start `SpringSecurityFormLoginApplication`.
2. **Login**: Go to `http://localhost:8080/login`.
3. **Fail Test**: Enter "admin/admin". Observe the **red error message**.
4. **Success Test**: Enter "geek/pass123". Observe the **Welcome Page**.
5. **Logout**: Click the button and verify you see the **blue logout message**.