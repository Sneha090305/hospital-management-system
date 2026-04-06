package com.example.hms.controller;

import com.example.hms.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    // LOGIN API
    @GetMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password) {

        // TEMPORARY HARDCODED CHECK (we improve later)
        if (username.equals("admin") && password.equals("admin")) {
            return jwtUtil.generateToken(username);
        } else {
            return "Invalid credentials";
        }
    }
}