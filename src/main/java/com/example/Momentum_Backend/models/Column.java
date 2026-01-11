package com.example.Momentum_Backend.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "columns")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class Column {
    @Id
    private String id;

    @Indexed
    private String boardId; // Reference to Board

    private String name; // e.g., "To Do", "In Progress", "Done"

    @Indexed
    private Integer position; // Order of columns on the board (0, 1, 2, ...)

    // Optional: color coding for columns
    private String color; // e.g., "#FF5733"

    // Optional: limit for work-in-progress
    private Integer taskLimit; // Max number of tasks allowed in this column

    @CreatedDate
    private Instant createdAt;
}
