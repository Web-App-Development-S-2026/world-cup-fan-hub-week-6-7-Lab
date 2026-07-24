package com.cpan228.World.Cup.Event.Hub.config;

import com.cpan228.World.Cup.Event.Hub.model.User;
import com.cpan228.World.Cup.Event.Hub.repository.UserRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements ApplicationRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(ApplicationArguments args) {

        if (!userRepository.existsByUsername("admin")) {

            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(
                    passwordEncoder.encode("admin123")
            );
            admin.setRole("ADMIN");

            userRepository.save(admin);

            System.out.println("Default administrator created.");
        }
    }
}