package com.backendPronet.controllers;

import com.backendPronet.dto.AuthRequest;
import com.backendPronet.dto.AuthResponse;
import com.backendPronet.services.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping
    public AuthResponse authenticate(@RequestBody AuthRequest request) {

        return authService.authenticate(request);
    }
}
