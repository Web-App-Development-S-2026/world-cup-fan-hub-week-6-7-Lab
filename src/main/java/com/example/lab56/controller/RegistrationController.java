package com.example.lab56.controller;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.lab56.model.User;
import com.example.lab56.repository.UserRepository;

@Controller
public class RegistrationController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public RegistrationController(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/register")
    public String showRegistrationPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @ModelAttribute("user") User user,
            Model model) {

        String username = user.getUsername();

        if (username == null || username.trim().isEmpty()) {
            model.addAttribute("error", "Username is required.");
            return "register";
        }

        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            model.addAttribute("error", "Password is required.");
            return "register";
        }

        username = username.trim();

        if (userRepository.existsByUsername(username)) {
            model.addAttribute("error", "That username already exists.");
            return "register";
        }

        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("USER");

        userRepository.save(user);

        return "redirect:/login?registered";
    }
}