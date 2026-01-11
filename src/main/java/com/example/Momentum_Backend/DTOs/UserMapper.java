package com.example.Momentum_Backend.DTOs;

import com.example.Momentum_Backend.models.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public User toEntity(UserRequestDTO dto){
        if (dto == null){
            return null;
        }
        return User.builder()
                .email(dto.getEmail())
                .username(dto.getUsername())
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .createdAt(dto.getCreatedAt())
                .password(dto.getPassword())
                .build();
    }

    public UserResponseDTO toResponse(User user){
        if (user == null){
            return null;
        }

        return UserResponseDTO.builder()
                .id(user.getId())
                .email(user.getEmail())
                .username(user.getUsername())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .createdAt(user.getCreatedAt())
                .build();
    }
}
