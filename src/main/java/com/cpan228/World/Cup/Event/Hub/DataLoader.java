package com.cpan228.World.Cup.Event.Hub;
import com.cpan228.World.Cup.Event.Hub.model.User;
import com.cpan228.World.Cup.Event.Hub.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements ApplicationRunner {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        // The admin user is seeded only if it doesn't already exist
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = User.builder().username("admin").password(passwordEncoder.encode("admin123")).role("ADMIN").build();
            userRepository.save(admin);
        }
    }
}