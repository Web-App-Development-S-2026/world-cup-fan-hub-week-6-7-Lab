package com.cpan228.World.Cup.Event.Hub.config;

import com.cpan228.World.Cup.Event.Hub.model.User;
import com.cpan228.World.Cup.Event.Hub.repository.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {
    
    private final UserRepository repository;
    private final PasswordEncoder pass;

    public DataLoader(UserRepository repository, PasswordEncoder pass) {
        this.repository = repository;
        this.pass = pass;
    }

    @Override
    public void run(String... args) throws Exception {
        if(repository.findByUsername("admin").isEmpty()) {

            User user = new User();

            user.setUsername("admin");
            user.setPassword(pass.encode("admin123"));
            user.setRole("ADMIN");

            repository.save(user);
            System.out.println("Admin user created");
        }
    }
}