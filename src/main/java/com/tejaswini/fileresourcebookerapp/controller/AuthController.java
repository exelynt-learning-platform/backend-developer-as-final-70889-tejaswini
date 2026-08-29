package com.tejaswini.fileresourcebookerapp.controller;

import com.tejaswini.fileresourcebookerapp.dto.LoginRequest;
import com.tejaswini.fileresourcebookerapp.dto.LoginResponse;
import com.tejaswini.fileresourcebookerapp.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        return ResponseEntity.ok(authService.authenticateUser(loginRequest));
    }
}