package com.example.Momentum_Backend.controllers;

import com.example.Momentum_Backend.DTOs.ColumnRequestDTO;
import com.example.Momentum_Backend.DTOs.ColumnResponseDTO;
import com.example.Momentum_Backend.models.User;
import com.example.Momentum_Backend.respositories.UserRepository;
import com.example.Momentum_Backend.services.BoardService;
import com.example.Momentum_Backend.services.ColumnService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/columns")
@RequiredArgsConstructor
public class ColumnController {
    private final ColumnService columnService;
    private final UserRepository userRepository;

    @PostMapping
    public ResponseEntity<ColumnResponseDTO> createColumn(
            @Valid @RequestBody ColumnRequestDTO request,
            Authentication authentication) {
        String email = authentication.getName();
        String userId = getUserId(email);
        ColumnResponseDTO response = columnService.createColumn(request, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ColumnResponseDTO> getColumnById(
            @PathVariable String id,
            Authentication authentication) {
        String email = authentication.getName();
        String userId = getUserId(email);
        ColumnResponseDTO response = columnService.getColumnById(id, userId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/board/{boardId}")
    public ResponseEntity<List<ColumnResponseDTO>> getColumnsByBoard(
            @PathVariable String boardId,
            Authentication authentication) {
        String email = authentication.getName();
        String userId = getUserId(email);
        List<ColumnResponseDTO> columns = columnService.getColumnsByBoardId(boardId, userId);
        return ResponseEntity.ok(columns);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ColumnResponseDTO> updateColumn(
            @PathVariable String id,
            @Valid @RequestBody ColumnRequestDTO request,
            Authentication authentication) {
        String email = authentication.getName();
        String userId = getUserId(email);
        ColumnResponseDTO response = columnService.updateColumn(id, request, userId);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteColumn(
            @PathVariable String id,
            Authentication authentication) {
        String email = authentication.getName();
        String userId = getUserId(email);
        columnService.deleteColumn(id, userId);
        return ResponseEntity.noContent().build();
    }

    private String getUserIdFromAuth(Authentication authentication) {
        return authentication.getName(); // Returns email
    }

    private String getUserId(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return user.getId();
    }

    
}
