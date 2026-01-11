package com.example.Momentum_Backend.DTOs;

import com.example.Momentum_Backend.models.Task;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class TaskMapper {
    public Task toEntity(TaskRequestDTO dto) {
        if (dto == null) {
            return null;
        }

        return Task.builder()
                .boardId(dto.getBoardId())
                .columnId(dto.getColumnId())
                .title(dto.getTitle())
                .description(dto.getDescription())
                .position(dto.getPosition())
                .priority(dto.getPriority())
                .dueDate(dto.getDueDate())
                .labels(dto.getLabels())
                .createdAt(Instant.now())
                .build();
    }

    public TaskResponseDTO toResponse(Task task) {
        if (task == null) {
            return null;
        }

        return TaskResponseDTO.builder()
                .id(task.getId())
                .boardId(task.getBoardId())
                .columnId(task.getColumnId())
                .title(task.getTitle())
                .description(task.getDescription())
                .position(task.getPosition())
                .priority(task.getPriority())
                .dueDate(task.getDueDate())
                .labels(task.getLabels())
                .createdAt(task.getCreatedAt())
                .build();
    }

    public void updateEntityFromDTO(Task task, TaskRequestDTO dto) {
        if (dto.getTitle() != null) {
            task.setTitle(dto.getTitle());
        }
        if (dto.getDescription() != null) {
            task.setDescription(dto.getDescription());
        }
        if (dto.getPriority() != null) {
            task.setPriority(dto.getPriority());
        }
        if (dto.getDueDate() != null) {
            task.setDueDate(dto.getDueDate());
        }
        if (dto.getLabels() != null) {
            task.setLabels(dto.getLabels());
        }
        if (dto.getPosition() != null) {
            task.setPosition(dto.getPosition());
        }
    }
}
