package com.example.lab56.config;

import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.RequestMatcher;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        RequestMatcher h2ConsoleMatcher = PathRequest.toH2Console();

        http
            .authorizeHttpRequests(authorize -> authorize
                // Anyone can access login, registration, CSS, and JavaScript
                .requestMatchers(
                    "/login",
                    "/register",
                    "/css/**",
                    "/js/**"
                ).permitAll()

                // Only administrators can create events and matches
                .requestMatchers(
                    "/create-event",
                    "/create-match"
                ).hasRole("ADMIN")

                // Only administrators can use the H2 console
                .requestMatchers(h2ConsoleMatcher).hasRole("ADMIN")

                // Everything else requires login
                .anyRequest().authenticated()
            )

            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/", true)
                .permitAll()
            )

            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            )

            // Do not require CSRF tokens for the H2 console
            .csrf(csrf -> csrf
                .ignoringRequestMatchers(h2ConsoleMatcher)
            )

            // Allow the H2 console to display inside a frame
            .headers(headers -> headers
                .frameOptions(frameOptions -> frameOptions.disable())
            );

        return http.build();
    }
}