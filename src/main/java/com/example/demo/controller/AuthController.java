package com.example.demo.controller;

import com.example.demo.model.user;
import com.example.demo.model.refreshtoken;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private UserRepository userRepository;

    // Register a new user
    @PostMapping("/register")
    public String register(@RequestBody user u) {
        userRepository.save(u);
        return "User registered successfully!";
    }

    // Login
    @PostMapping("/login")
    public String login(@RequestBody user u) {
        user loggedUser = authService.login(u.getUserId(), u.getHashedPassword());
        if (loggedUser != null) {
            refreshtoken rt = authService.createRefreshToken(loggedUser);
            return "Login successful! Refresh token: " + rt.getTokenHash();
        } else {
            return "Invalid username or password";
        }
    }
}
