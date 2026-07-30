package com.cpan228.World.Cup.Event.Hub.service;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.cpan228.World.Cup.Event.Hub.model.User;
import com.cpan228.World.Cup.Event.Hub.repository.UserRepository;

@Service
public class UserDetailsService
        implements org.springframework.security.core.userdetails.UserDetailsService {

    private final UserRepository userRepository;

    public UserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public org.springframework.security.core.userdetails.UserDetails loadUserByUsername(
            String username) throws UsernameNotFoundException {

        User savedUser = userRepository.findByUsername(username.trim())
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "No account found for username: " + username
                        )
                );

        return org.springframework.security.core.userdetails.User
                .withUsername(savedUser.getUsername())
                .password(savedUser.getPassword())
                .roles(savedUser.getRole())
                .build();
    }
}