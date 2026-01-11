package com.example.Momentum_Backend.DTOs;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.List;

@Data
@Builder
public class BoardResponseDTO {
    private String id;
    private String ownerId;
    private String title;
    private String description;
    private String backgroundColor;
    private String coverImage;
    private List<String> memberIds;
    private Instant createdAt;
    private Instant updatedAt;
}
