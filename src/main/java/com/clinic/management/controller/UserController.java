package com.clinic.management.controller;

import com.clinic.management.entity.User;
import com.clinic.management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping
    public User registerUser(@RequestBody User user) {
        return userRepository.save(user);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }


    @PostMapping("/login")
    public String login(@RequestBody User loginRequest) {
        User existingUser = userRepository.findByUsername(loginRequest.getUsername());
        if (existingUser != null && existingUser.getPassword().equals(loginRequest.getPassword())) {
            return "Login Successful! Role: " + existingUser.getRole();
        }
        return "Invalid Credentials";
    }
}