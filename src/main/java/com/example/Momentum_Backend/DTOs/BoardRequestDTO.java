package com.example.Momentum_Backend.DTOs;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Data
public class BoardRequestDTO {
    @NotBlank(message = "Title is required")
    private String title;

    private String description;
    private String backgroundColor;
    private String coverImage;
    private List<String> memberIds;
}
