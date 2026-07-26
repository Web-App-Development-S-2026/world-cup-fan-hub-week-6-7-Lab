package com.cpan228.World.Cup.Event.Hub.controllers;

import com.cpan228.World.Cup.Event.Hub.model.User;
import com.cpan228.World.Cup.Event.Hub.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RegistrationController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/register")
    public String registerForm() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @RequestParam String username,
            @RequestParam String password
    ) {
        // Check if username already exists
        if (userRepository.findByUsername(username) != null) {
            return "redirect:/register?error";
        }

        // Create new user
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password)); // BCrypt
        user.setRole("USER"); // Default role

        userRepository.save(user);

        return "redirect:/login";
    }
}
