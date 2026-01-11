package com.example.Momentum_Backend.DTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
public class LoginRequestDTO {
    private String email;
    private String password;
}
