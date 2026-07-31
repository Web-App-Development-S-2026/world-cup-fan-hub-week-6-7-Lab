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

  public DataLoader(UserRepository userRepository, PasswordEncoder passwordEncoder) {
    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
  }

  @Override
  public void run(ApplicationArguments args) throws Exception {
    System.out.println(">>> DATALOADER RUNNING NOW <<<");

    // Use .orElse(null) since findByUsername returns Optional<User>
    User existingAdmin = userRepository.findByUsername("admin").orElse(null);

    if (existingAdmin == null) {
      User admin = User.builder()
          .username("admin")
          .password(passwordEncoder.encode("admin123"))
          .role("ADMIN")
          .build();

      userRepository.save(admin);
      System.out.println("--> Seeded default admin user: admin / admin123 meep meep");
    } else {
      System.out.println("--> Admin user already exists in DB!");
    }
  }
}
