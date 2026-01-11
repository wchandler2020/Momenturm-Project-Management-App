package com.example.Momentum_Backend.controllers;

import com.example.Momentum_Backend.DTOs.BoardRequestDTO;
import com.example.Momentum_Backend.DTOs.BoardResponseDTO;
import com.example.Momentum_Backend.models.User;
import com.example.Momentum_Backend.respositories.UserRepository;
import com.example.Momentum_Backend.services.BoardService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/boards")
@RequiredArgsConstructor
public class BoardController {
    private final BoardService boardService;
    private UserRepository userRepository;

    @PostMapping
    public ResponseEntity<BoardResponseDTO> createBoard(
            @Valid @RequestBody BoardRequestDTO request,
            Authentication authentication) {
//        String userId = getUserIdFromAuth(authentication);
        String email = authentication.getName();
        String userId = getUserId(email);
        BoardResponseDTO response = boardService.createBoard(request, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BoardResponseDTO> getBoardById(
            @PathVariable String id,
            Authentication authentication) {
//        String userId = getUserIdFromAuth(authentication);
        String email = authentication.getName();
        String userId = getUserId(email);
        BoardResponseDTO response = boardService.getBoardById(id, userId);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<BoardResponseDTO>> getUserBoards(Authentication authentication) {
//        String userId = getUserIdFromAuth(authentication);
        String email = authentication.getName();
        String userId = getUserId(email);
        List<BoardResponseDTO> boards = boardService.getUserBoards(userId);
        return ResponseEntity.ok(boards);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BoardResponseDTO> updateBoard(
            @PathVariable String id,
            @Valid @RequestBody BoardRequestDTO request,
            Authentication authentication) {
//        String userId = getUserIdFromAuth(authentication);
        String email = authentication.getName();
        String userId = getUserId(email);
        BoardResponseDTO response = boardService.updateBoard(id, request, userId);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBoard(
            @PathVariable String id,
            Authentication authentication) {
        String email = authentication.getName();
        String userId = getUserId(email);
        boardService.deleteBoard(id, userId);
        return ResponseEntity.noContent().build();
    }

    // Helper method to extract user email from authentication
    // You'll need to get the actual user ID from the email
    private String getUserIdFromAuth(Authentication authentication) {
        // For now, return email - you may want to change this to return actual userId
        // by looking up the user in the database
        return authentication.getName(); // This returns the email
    }

    private String getUserId(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return user.getId();
    }
}
