package com.cpan228.World.Cup.Event.Hub.config;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.cpan228.World.Cup.Event.Hub.model.User;
import com.cpan228.World.Cup.Event.Hub.repository.UserRepository;

@Component
public class DataLoader implements ApplicationRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(ApplicationArguments args) {

        if (!userRepository.existsByUsername("admin")) {

            User adminAccount = new User();

            adminAccount.setUsername("admin");
            adminAccount.setPassword(
                    passwordEncoder.encode("admin123")
            );
            adminAccount.setRole("ADMIN");

            userRepository.save(adminAccount);

            System.out.println(
                    "Admin account created successfully."
            );
        }
    }
}