package com.example.Momentum_Backend.DTOs;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Data
@Builder
public class TaskResponseDTO {
    private String id;
    private String boardId;
    private String columnId;
    private String title;
    private String description;
    private Integer position;
    private String priority;
    private LocalDate dueDate;
    private List<String> labels;
    private Instant createdAt;
}
