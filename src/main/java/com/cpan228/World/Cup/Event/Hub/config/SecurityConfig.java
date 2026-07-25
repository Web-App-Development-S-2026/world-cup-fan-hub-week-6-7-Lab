package com.cpan228.World.Cup.Event.Hub.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
    
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)throws Exception {

        http
            .authorizeHttpRequests(auth -> auth

                // pages for everyone
                .requestMatchers("/login", "/register", "/css/**", "/js/**").permitAll()

                // admin only pages
                .requestMatchers("/create-event", "/create-match", "/h2-console/**").hasRole("ADMIN")

                // everything else requires authenticated user
                .anyRequest().authenticated()
            )

            // login configuration
            .formLogin(login -> login
                .loginPage("/login")
                .defaultSuccessUrl("/", true)
                .permitAll()
            )

            // logout configuration
            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                 .permitAll()
            )

            // H2 console needs disabled
            .csrf(csrf -> csrf
                .ignoringRequestMatchers("/h2-console/**")
            )

            .headers(headers -> headers
                .frameOptions(frame -> frame.disable())
            );

        return http.build();
    }
}