package com.example.Momentum_Backend.DTOs;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class TaskRequestDTO {
    @NotBlank(message = "Board ID is required")
    private String boardId;

    @NotBlank(message = "Column ID is required")
    private String columnId;

    @NotBlank(message = "Title is required")
    private String title;

    private String description;
    private Integer position;
    private String priority; // LOW, MEDIUM, HIGH
    private LocalDate dueDate;
    private List<String> labels;
}
