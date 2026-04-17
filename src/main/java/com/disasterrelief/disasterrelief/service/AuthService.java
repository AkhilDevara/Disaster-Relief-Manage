package com.disasterrelief.disasterrelief.service;

import com.disasterrelief.disasterrelief.dto.AuthResponse;
import com.disasterrelief.disasterrelief.entity.AuditLog;
import com.disasterrelief.disasterrelief.entity.User;
import com.disasterrelief.disasterrelief.repository.AuditLogRepository;
import com.disasterrelief.disasterrelief.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor // Automatically injects all 'final' fields
public class AuthService {

    private final UserRepository userRepository;
    private final AuditLogRepository auditLogRepository;
    private final JwtService jwtService; // Need this for tokens
    private final PasswordEncoder passwordEncoder; // Need this for encryption
    private final AuthenticationManager authenticationManager; // Need this for login

    public AuthResponse register(User user) {
        // Encrypt the password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User savedUser = userRepository.save(user);

        // Audit Log
        AuditLog log = AuditLog.builder()
                .action("USER_REGISTERED")
                .userId(savedUser.getUserId())
                .timestamp(LocalDateTime.now())
                .build();
        auditLogRepository.save(log);

        // Generate token immediately after registration
        String jwtToken = jwtService.generateToken(savedUser);
        return AuthResponse.builder().token(jwtToken).build();
    }

    public AuthResponse login(String email, String password) {
        // This checks if the user exists and the password matches (using BCrypt)
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, password)
        );

        var user = userRepository.findByEmail(email)
                .orElseThrow();

        // Audit the login
        AuditLog log = AuditLog.builder()
                .action("USER_LOGIN")
                .userId(user.getUserId())
                .timestamp(LocalDateTime.now())
                .build();
        auditLogRepository.save(log);

        // Generate and return the token
        String jwtToken = jwtService.generateToken(user);
        return AuthResponse.builder().token(jwtToken).build();
    }
}