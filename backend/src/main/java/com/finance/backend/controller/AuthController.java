
package com.finance.backend.controller;

import com.finance.backend.dto.RegisterRequest;
import com.finance.backend.entity.User;
import com.finance.backend.service.UserService;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.finance.backend.dto.LoginRequest;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(
            @Valid @RequestBody RegisterRequest request) {

        User user = userService.registerUser(request);

        return ResponseEntity.ok(
                "Registration successful! Welcome, " + user.getFullName());
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(
            @Valid @RequestBody LoginRequest request) {

        User user = userService.loginUser(request);

        return ResponseEntity.ok(
                "Login successful! Welcome, " + user.getFullName());
    }
}
