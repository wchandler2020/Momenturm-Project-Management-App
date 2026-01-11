package com.example.Momentum_Backend.DTOs;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ColumnRequestDTO {
    @NotBlank(message = "Board ID is required")
    private String boardId;

    @NotBlank(message = "Column name is required")
    private String name;

    private Integer position;
    private String color;
    private Integer taskLimit;
}
