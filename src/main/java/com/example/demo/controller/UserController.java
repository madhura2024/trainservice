package com.example.demo.controller;

import com.example.demo.model.user;
import com.example.demo.service.userservice;
import org.springframework.web.bind.annotation.*;
  import com.example.demo.model.ticket;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final userservice userService;

    public UserController(userservice userService) {
        this.userService = userService;
    }

    // Signup
    @PostMapping("/signup")
    public String signup(@RequestBody user u) {
        userService.signup(u);
        return "User signed up successfully!";
    }

    // Login
    @PostMapping("/login")
    public String login(@RequestBody user u) {
        user loggedIn = userService.login(u.getName(), u.getHashedPassword());
        return (loggedIn != null) ? "Login successful!" : "Login failed!";
    }

    // View booked tickets
  // add this import

@GetMapping("/tickets/{userId}")
public List<ticket> viewTickets(@PathVariable Long userId) {
    user u = userService.findByUserId(userId);
    return (u != null) ? u.getTicketsBooked() : List.of();
}

}
