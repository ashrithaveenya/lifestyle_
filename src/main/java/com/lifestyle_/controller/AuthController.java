package com.lifestyle_.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.lifestyle_.dto.LoginResponse;
import com.lifestyle_.dto.UserDTO;
import com.lifestyle_.request.LoginRequest;
import com.lifestyle_.request.RegisterRequest;
import com.lifestyle_.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public UserDTO register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}