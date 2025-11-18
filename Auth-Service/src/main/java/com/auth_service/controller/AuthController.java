package com.auth_service.controller;

import com.auth_service.dto.RegisterRequest;
import com.auth_service.model.LoginRequest;
import com.auth_service.model.LoginResponse;
import com.auth_service.service.JwtService;
import com.auth_service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {


    private final UserService userService;
    private final JwtService jwtService;


    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        boolean ok = userService.register(req.getUsername(), req.getPassword());
        if (!ok) return ResponseEntity.badRequest().body("User already exists");
        return ResponseEntity.ok("registered");
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        boolean valid = userService.validate(req.getUsername(), req.getPassword());
        if (!valid) return ResponseEntity.status(401).body("invalid credentials");


        String token = jwtService.generateToken(req.getUsername());
        return ResponseEntity.ok(new LoginResponse(token));
    }
}
