package com.example.Momentum_Backend.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TaskMoveDTO {
    @NotBlank(message = "Target column ID is required")
    private String targetColumnId;

    @NotNull(message = "Position is required")
    private Integer position;
}
