package com.example.inventory.controller;

import com.example.inventory.model.User;
import com.example.inventory.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    // ================= SIGNUP =================
    @PostMapping("/signup")
    public User signup(@RequestBody User user) {
        return userRepository.save(user);
    }

    // ================= LOGIN =================
    @PostMapping("/login")
    public User login(@RequestBody User loginUser) {

        Optional<User> userOpt =
                userRepository.findByUsername(loginUser.getUsername());

        if (userOpt.isPresent()
                && userOpt.get().getPassword().equals(loginUser.getPassword())) {

            return userOpt.get();
        }

        throw new RuntimeException("Invalid username or password");
    }
}