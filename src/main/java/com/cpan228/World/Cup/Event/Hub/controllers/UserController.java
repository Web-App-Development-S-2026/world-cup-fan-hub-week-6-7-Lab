package com.cpan228.World.Cup.Event.Hub.controllers;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.cpan228.World.Cup.Event.Hub.model.User;
import com.cpan228.World.Cup.Event.Hub.repository.UserRepository;

@Controller
public class UserController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String displayLoginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String displayRegistrationPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @ModelAttribute("user") User user,
            BindingResult bindingResult) {

        String username = user.getUsername() == null ? "" : user.getUsername().trim();
        String password = user.getPassword() == null ? "" : user.getPassword();

        if (username.isEmpty()) {
            bindingResult.rejectValue("username", "username.empty", "Username is required");
        } else if (userRepository.existsByUsername(username)) {
            bindingResult.rejectValue("username", "username.exists", "That username already exists");
        }

        if (password.isBlank()) {
            bindingResult.rejectValue("password", "password.empty", "Password is required");
        } else if (password.length() < 6) {
            bindingResult.rejectValue("password", "password.short", "Password must have at least 6 characters");
        }

        if (bindingResult.hasErrors()) {
            return "register";
        }

        user.setId(null);
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole("USER");
        userRepository.save(user);

        return "redirect:/login?registered";
    }
}
