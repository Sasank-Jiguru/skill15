package com.example.jwt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.web.bind.annotation.*;

import com.example.jwt.model.User;
import com.example.jwt.repository.UserRepository;
import com.example.jwt.security.JwtUtil;

@RestController
@CrossOrigin
public class AuthController {

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepository repo;

    // LOGIN → Generate JWT
    @PostMapping("/login")
    public String login(@RequestBody User user) {

        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        user.getUsername(),
                        user.getPassword()
                )
        );

        return jwtUtil.generateToken(user.getUsername());
    }

    // ADMIN APIs
    @PostMapping("/admin/add")
    public String add() {
        return "Admin added employee";
    }

    @DeleteMapping("/admin/delete")
    public String delete() {
        return "Admin deleted employee";
    }

    // EMPLOYEE API
    @GetMapping("/employee/profile")
    public String profile() {
        return "Employee profile data";
    }
}