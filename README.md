# Lab 5 & 6 - Spring Security (Authentication & Role-Based Authorization)

## Course Information

**Course:** CPAN 228  
**Topic:** Spring Security — Authentication, Authorization & SecurityFilterChain

## Overview

In Lab 4 you built custom queries and pagination on top of the existing WatchEvent/Team application. In this lab you will secure that same application using Spring Security.

The project already has home, matches, and watch event pages built. However, you will need to create a simple login page and a user registration flow. Your job is to wire up the security layer: add the dependency, configure the filter chain, implement user loading, protect the right routes, and make sure regular users cannot access admin pages.

By the end of this lab, unauthenticated users will be redirected to login, regular Users will only be able to reach their own pages (viewing matches and events), and Admins will have full access to Match and Watch Event management (adding matches and creating events) — including the H2 console.

## Domain Model

| Role  | Who they are          | What they can access                                          |
| ----- | --------------------- | ------------------------------------------------------------- |
| USER  | Self-registered users | Dashboard / lists only (`/`, `/events`, `/matches`, `/about`) |
| ADMIN | Seeded on startup     | Everything — create-event, create-match, H2 console           |

## Getting Started

### GitHub Setup

1. **Create a Feature Branch**
   ```bash
   git checkout -b feature/lab5-yourname
   ```
2. **Run the Starter Project**
   ```bash
   mvn spring-boot:run
   ```

---

## Lab 5 & 6 Assignment

### Part 1 — Add the Spring Security Dependency

Open `pom.xml` and add two dependencies inside the `<dependencies>` block:

- `spring-boot-starter-security` from the `org.springframework.boot` group
- `thymeleaf-extras-springsecurity6` from the `org.thymeleaf.extras` group

### Part 2 — Update the User Entity

Create a `User` entity that will serve as the application's user. It needs fields to support authentication:

- `id`
- `username`
- `password` (BCrypt-encoded)
- `role` (e.g. "USER" or "ADMIN")

### Part 3 — Implement UserDetailsService

Create a new class called `UserDetailsService` in your service package. It should:

- Implement the `UserDetailsService` interface from Spring Security
- Be annotated with `@Service`
- `@Autowired` your `UserRepository`
- Override the `loadUserByUsername` method to look up a `User` by username from the database
- Return a Spring Security `UserDetails` object built from the User's username, password, and role.
  - Hint: Use the `User` builder from `org.springframework.security.core.userdetails`. Call `.roles(user.getRole())`.

If no user is found, throw a `UsernameNotFoundException`.

### Part 4 — Create the SecurityConfig

Create a new class called `SecurityConfig` in a config package:

- Be annotated with `@Configuration` and `@EnableWebSecurity`
- Define a `PasswordEncoder` bean that uses `BCryptPasswordEncoder`
- Define a `SecurityFilterChain` bean that configures the following rules (in order):
  - `/login`, `/register`, `/css/**`, `/js/**` -> Everyone (no login required)
  - `/create-event`, `/create-match` -> `ADMIN` only
  - `/h2-console/**` -> `ADMIN` only
  - Everything else -> Any authenticated user
- Configure form login to use `/login` as the login page and redirect to `/` on success
- Configure logout to redirect to `/login?logout` on success
- Disable the `X-Frame-Options` header and disable CSRF for the H2 console path.

### Part 5 — Create the Login Page

- Create `login.html` under `src/main/resources/templates/`
- Build an HTML form that POSTs to `/login` with `username` and `password` inputs
- Add a controller method to serve the login view (`GET /login`)

### Part 6 — Create Registration Flow

- Implement `GET /register` and `POST /register` in `UserController` (or `RegistrationController`)
- Create `register.html` template
- Encode the password with `BCrypt` before saving to database
- Assign the role "USER" to self-registered users

### Part 7 — Seed an Admin User with DataLoader

- Create a `DataLoader` implementing `ApplicationRunner`
- Check if a user with username "admin" exists; if not, seed them with password "admin123" and role "ADMIN"

### Part 8 — Protect the Navigation Links in Thymeleaf

- Add the namespace `xmlns:sec="http://www.thymeleaf.org/extras/spring-security"` to `navbar.html`
- Use `sec:authorize="hasRole('ADMIN')"` to wrap the create links and H2 links
- Add a logout button visible to all authenticated users using `sec:authorize="isAuthenticated()"`
