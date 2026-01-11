package com.example.Momentum_Backend.controllers;

import com.example.Momentum_Backend.DTOs.TaskMoveDTO;
import com.example.Momentum_Backend.DTOs.TaskRequestDTO;
import com.example.Momentum_Backend.DTOs.TaskResponseDTO;
import com.example.Momentum_Backend.models.User;
import com.example.Momentum_Backend.respositories.UserRepository;
import com.example.Momentum_Backend.services.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;
    private final UserRepository userRepository;

    @PostMapping
    public ResponseEntity<TaskResponseDTO> createTask(
            @Valid @RequestBody TaskRequestDTO request,
            Authentication authentication) {
//        String userId = getUserIdFromAuth(authentication);
        String email = authentication.getName();
        String userId = getUserId(email);
        TaskResponseDTO response = taskService.createTask(request, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> getTaskById(
            @PathVariable String id,
            Authentication authentication) {
//        String userId = getUserIdFromAuth(authentication);
        String email = authentication.getName();
        String userId = getUserId(email);
        TaskResponseDTO response = taskService.getTaskById(id, userId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/board/{boardId}")
    public ResponseEntity<List<TaskResponseDTO>> getTasksByBoard(
            @PathVariable String boardId,
            Authentication authentication) {
//        String userId = getUserIdFromAuth(authentication);
        String email = authentication.getName();
        String userId = getUserId(email);
        List<TaskResponseDTO> tasks = taskService.getTasksByBoardId(boardId, userId);
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/column/{columnId}")
    public ResponseEntity<List<TaskResponseDTO>> getTasksByColumn(
            @PathVariable String columnId,
            Authentication authentication) {
//        String userId = getUserIdFromAuth(authentication);
        String email = authentication.getName();
        String userId = getUserId(email);
        List<TaskResponseDTO> tasks = taskService.getTasksByColumnId(columnId, userId);
        return ResponseEntity.ok(tasks);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> updateTask(
            @PathVariable String id,
            @Valid @RequestBody TaskRequestDTO request,
            Authentication authentication) {
//        String userId = getUserIdFromAuth(authentication);
        String email = authentication.getName();
        String userId = getUserId(email);
        TaskResponseDTO response = taskService.updateTask(id, request, userId);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/move")
    public ResponseEntity<TaskResponseDTO> moveTask(
            @PathVariable String id,
            @Valid @RequestBody TaskMoveDTO moveRequest,
            Authentication authentication) {
//        String userId = getUserIdFromAuth(authentication);
        String email = authentication.getName();
        String userId = getUserId(email);
        TaskResponseDTO response = taskService.moveTask(id, moveRequest, userId);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(
            @PathVariable String id,
            Authentication authentication) {
//        String userId = getUserIdFromAuth(authentication);
        String email = authentication.getName();
        String userId = getUserId(email);
        taskService.deleteTask(id, userId);
        return ResponseEntity.noContent().build();
    }

    private String getUserIdFromAuth(Authentication authentication) {
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return user.getId();
    }

    private String getUserId(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return user.getId();
    }
}