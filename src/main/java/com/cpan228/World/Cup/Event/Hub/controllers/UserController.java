package com.cpan228.World.Cup.Event.Hub.controllers;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.cpan228.World.Cup.Event.Hub.model.User;
import com.cpan228.World.Cup.Event.Hub.repository.UserRepository;

@Controller
public class UserController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserController(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String showRegistrationPage(Model model) {
        model.addAttribute("newUser", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @ModelAttribute("newUser") User newUser,
            Model model) {

        String username = newUser.getUsername();
        String password = newUser.getPassword();

        if (username == null || username.isBlank()) {
            model.addAttribute(
                    "registrationError",
                    "Please enter a username."
            );
            return "register";
        }

        if (password == null || password.length() < 6) {
            model.addAttribute(
                    "registrationError",
                    "Your password must contain at least 6 characters."
            );
            return "register";
        }

        if (userRepository.existsByUsername(username.trim())) {
            model.addAttribute(
                    "registrationError",
                    "That username is already being used."
            );
            return "register";
        }

        newUser.setUsername(username.trim());
        newUser.setPassword(passwordEncoder.encode(password));
        newUser.setRole("USER");

        userRepository.save(newUser);

        return "redirect:/login?registered";
    }
}