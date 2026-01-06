package com.SpringExample.Spring_demo.controller;

import com.SpringExample.Spring_demo.dto.LoginRequest;
import com.SpringExample.Spring_demo.dto.RegisterRequest;
import com.SpringExample.Spring_demo.entity.User;
import com.SpringExample.Spring_demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin("*")
public class UserController {

    private final UserService userService;

    // REGISTER
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        User saved = userService.registerUser(req);
        return ResponseEntity.ok(saved);
    }

    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        User loggedIn = userService.login(req.getEmail(), req.getPassword());

        if (loggedIn == null) {
            return ResponseEntity.status(401).body(Map.of("error", "Invalid credentials"));
        }

        return ResponseEntity.ok(Map.of(
                "message", "Login successful",
                "user", loggedIn
        ));
    }

}
