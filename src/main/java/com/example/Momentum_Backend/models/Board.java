package com.example.Momentum_Backend.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "boards")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class Board {
    @Id
    private String id;

    @Indexed
    private String ownerId; // Reference to User who owns the board

    private String title;
    private String description;

    // For future collaboration feature
    @Builder.Default
    private List<String> memberIds = new ArrayList<>(); // List of User IDs who can access

    // Optional: background color or theme
    private String backgroundColor;
    private String coverImage; // URL to cover image

    @CreatedDate
    private Instant createdAt;

    @LastModifiedDate
    private Instant updatedAt;
}
