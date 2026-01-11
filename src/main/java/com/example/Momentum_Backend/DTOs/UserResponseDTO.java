package com.example.Momentum_Backend.DTOs;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class UserResponseDTO {
    private String id;
    private String email;
    private String firstName;
    private String lastName;
    private String username;
    private Instant createdAt;
}
