package com.example.Momentum_Backend.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "tasks")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class Task {
    @Id
    private String id;

    // Foreign key references - indexed for query performance
    @Indexed
    private String boardId;  // Reference to Board

    @Indexed
    private String columnId; // Reference to Column

    @Indexed
    private String createdBy; // Reference to User who created the task

    private String assignedTo; // Reference to User (optional, can be null)

    // Task details
    private String title;
    private String description;

    @Indexed
    private Integer position;  // for drag-drop ordering within column

    private String priority;   // LOW, MEDIUM, HIGH (consider enum)
    private LocalDate dueDate;

    @Builder.Default
    private List<String> labels = new ArrayList<>();

    // Audit fields
    @CreatedDate
    private Instant createdAt;

    @LastModifiedDate
    private Instant updatedAt;
}