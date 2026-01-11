package com.example.Momentum_Backend.DTOs;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class ColumnResponseDTO {
    private String id;
    private String boardId;
    private String name;
    private Integer position;
    private String color;
    private Integer taskLimit;
    private Instant createdAt;
}
