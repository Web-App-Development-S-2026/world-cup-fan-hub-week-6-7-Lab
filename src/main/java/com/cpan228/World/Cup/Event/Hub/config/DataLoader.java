package com.cpan228.World.Cup.Event.Hub.config;

import com.cpan228.World.Cup.Event.Hub.model.User;
import com.cpan228.World.Cup.Event.Hub.repository.UserRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements ApplicationRunner {

    private final UserRepository userRepo;
    private final PasswordEncoder pwdEncoder;

    public DataLoader(UserRepository userRepo, PasswordEncoder pwdEncoder) {
        this.userRepo = userRepo;
        this.pwdEncoder = pwdEncoder;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        if(userRepo.findByUsername("admin").isEmpty()) {
            User user = new User();
            user.setUsername("admin");
            user.setPassword(pwdEncoder.encode("admin123"));
            user.setRole("ADMIN");
            userRepo.save(user);
        }
    }
}
