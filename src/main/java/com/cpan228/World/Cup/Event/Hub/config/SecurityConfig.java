package com.cpan228.World.Cup.Event.Hub.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http

                .authorizeHttpRequests(auth -> auth

                        .requestMatchers("/login",
                                         "/register",
                                         "/css/**",
                                         "/js/**")
                        .permitAll()

                        .requestMatchers("/create-event",
                                         "/create-match")
                        .hasRole("ADMIN")

                        .requestMatchers("/h2-console/**")
                        .hasRole("ADMIN")

                        .anyRequest()
                        .authenticated()

                )

                .formLogin(login -> login

                        .loginPage("/login")
                        .defaultSuccessUrl("/", true)
                        .permitAll()

                )

                .logout(logout -> logout

                        .logoutSuccessUrl("/login?logout")
                        .permitAll()

                );

        http.headers(headers ->
                headers.frameOptions(Customizer.withDefaults()).disable());

        http.csrf(csrf ->
                csrf.ignoringRequestMatchers("/h2-console/**"));

        return http.build();
    }

}