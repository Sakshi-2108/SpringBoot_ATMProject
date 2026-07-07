package com.verinite.atm_application.service.impl;

import com.verinite.atm_application.dto.LoginRequest;
import com.verinite.atm_application.dto.LoginResponse;
import com.verinite.atm_application.dto.RegisterRequest;
import com.verinite.atm_application.entity.User;
import com.verinite.atm_application.repository.UserRepository;
import com.verinite.atm_application.service.AuthService;
import com.verinite.atm_application.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.verinite.atm_application.util.JwtUtil;
import java.time.LocalDateTime;
import org.springframework.security.crypto.password.PasswordEncoder;
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    @Override

    public String register(RegisterRequest request) {

        // Manual Validation
        if (request.getEmail() == null || request.getEmail().trim().isEmpty()) {
            throw new RuntimeException("Email is required");
        }

        if (!request.getEmail().matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$")) {
            throw new RuntimeException("Incorrect Email Format");
        }
        if (request.getUsername() == null || request.getUsername().trim().isEmpty()) {
            throw new RuntimeException("Username is required");
        }

        if (request.getPassword() == null || request.getPassword().trim().isEmpty()) {
            throw new RuntimeException("Password is required");
        }

        /*if (request.getEmail() == null || request.getEmail().trim().isEmpty()) {
            throw new RuntimeException("Email is required");
        }*/

        if (request.getMobile() == null || request.getMobile().trim().isEmpty()) {
            throw new RuntimeException("Mobile is required");
        }

        if (request.getRole() == null || request.getRole().trim().isEmpty()) {
            throw new RuntimeException("Role is required");
        }

        // Duplicate Mobile Check
        if (userRepository.existsByMobile(request.getMobile())) {
            throw new RuntimeException("Mobile Number already exists");
        }

        // Duplicate Username Check
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        // Duplicate Email Check
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))// BCrypt later
                .email(request.getEmail())
                .mobile(request.getMobile())
                .role(request.getRole())
                .enabled(true)
                .createdAt(LocalDateTime.now())
                .build();

        userRepository.save(user);

        return "User Registered Successfully";
    }
    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Invalid Username"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid Password");
        }

        // Generate JWT Token
        String token = jwtUtil.generateToken(user.getUsername());

        return new LoginResponse(token, "Login Successful");
    }

}
