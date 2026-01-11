package com.example.Momentum_Backend.controllers;

import com.example.Momentum_Backend.DTOs.LoginRequestDTO;
import com.example.Momentum_Backend.DTOs.LoginResponseDTO;
import com.example.Momentum_Backend.DTOs.UserMapper;
import com.example.Momentum_Backend.DTOs.UserResponseDTO;
import com.example.Momentum_Backend.models.User;
import com.example.Momentum_Backend.respositories.UserRepository;
import com.example.Momentum_Backend.security.JwtUtil;
import com.example.Momentum_Backend.services.AuthService;
import com.example.Momentum_Backend.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO request) {
        LoginResponseDTO response = authService.login(request);
        return ResponseEntity.ok(response);
    }


    @PostMapping("/refresh")
    public ResponseEntity<LoginResponseDTO> refreshToken(@RequestHeader("Authorization") String token) {
        String jwt = token.substring(7);
        String email = jwtUtil.extractEmail(jwt);

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String newToken = jwtUtil.generateToken(user.getEmail());

        return ResponseEntity.ok(LoginResponseDTO.builder()
                .token(newToken)
                .type("Bearer")
                .user(userMapper.toResponse(user))
                .build());
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponseDTO> getCurrentUser(Authentication authentication) {
        String email = authentication.getName();
        UserResponseDTO user = userService.getUserByEmail(email);
        return ResponseEntity.ok(user);
    }
}
