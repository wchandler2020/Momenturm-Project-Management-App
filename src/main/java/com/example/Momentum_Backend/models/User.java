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

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "auth_user")
public class User {
    @Id
    private String id;
    private String username;
    private String firstName;
    private String lastName;
    @Indexed(unique = true)
    private String email;
    private String password;
    @CreatedDate
    private Instant createdAt;
}
