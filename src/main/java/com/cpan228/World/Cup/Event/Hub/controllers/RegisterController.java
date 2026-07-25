package com.cpan228.World.Cup.Event.Hub.controllers;

import com.cpan228.World.Cup.Event.Hub.model.User;
import com.cpan228.World.Cup.Event.Hub.service.UserService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class RegisterController {
    
    private UserService userService;

    public RegisterController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String displayRegister() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam String username, @RequestParam String password, Model model) {
        
        if(userService.getUserByUsername(username)) {
            model.addAttribute("error", "Username: " + username + " already exists");
            return "register";
        }

        User user = new User();

        user.setUsername(username);
        user.setPassword(password);
        user.setRole("USER");

        userService.registerUser(user);

        return "redirect:/login?success";
    }
}