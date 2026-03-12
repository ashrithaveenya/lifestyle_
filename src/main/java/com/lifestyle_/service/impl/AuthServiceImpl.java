package com.lifestyle_.service.impl;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lifestyle_.dto.LoginResponse;
import com.lifestyle_.dto.UserDTO;
import com.lifestyle_.entity.User;
import com.lifestyle_.entity.UserRole;
import com.lifestyle_.repository.UserRepository;
import com.lifestyle_.request.LoginRequest;
import com.lifestyle_.request.RegisterRequest;
import com.lifestyle_.service.AuthService;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    // ================= REGISTER =================
    @Override
    public UserDTO register(RegisterRequest request) {

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setPassword(request.getPassword());

        user.setRole(UserRole.valueOf(request.getRole().toUpperCase()));

        user.setLatitude(request.getLatitude());
        user.setLongitude(request.getLongitude());

        user.setActive(true);
        user.setCreatedAt(LocalDateTime.now());

        User savedUser = userRepository.save(user);

        UserDTO dto = new UserDTO();
        dto.setUserId(savedUser.getUserId());
        dto.setName(savedUser.getName());
        dto.setEmail(savedUser.getEmail());
        dto.setPhone(savedUser.getPhone());
        dto.setRole(savedUser.getRole());

        return dto;
    }

    // ================= LOGIN =================
    @Override
    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        LoginResponse response = new LoginResponse();

        response.setUserId(user.getUserId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole().toString());

        // Temporary token (later you can implement JWT)
        response.setToken("LOGIN_SUCCESS");

        return response;
    }

    // ================= LOGOUT =================
    @Override
    public void logout(String token) {
        // JWT logout logic can be implemented later
    }

    // ================= TOKEN VALIDATION =================
    @Override
    public boolean validateToken(String token) {
        return true;
    }
}