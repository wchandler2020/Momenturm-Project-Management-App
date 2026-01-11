package com.example.Momentum_Backend.services;

import com.example.Momentum_Backend.DTOs.TaskMapper;
import com.example.Momentum_Backend.DTOs.TaskMoveDTO;
import com.example.Momentum_Backend.DTOs.TaskRequestDTO;
import com.example.Momentum_Backend.DTOs.TaskResponseDTO;
import com.example.Momentum_Backend.models.Board;
import com.example.Momentum_Backend.models.Task;
import com.example.Momentum_Backend.respositories.BoardRepository;
import com.example.Momentum_Backend.respositories.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final BoardRepository boardRepository;
    private final TaskMapper taskMapper;

    public TaskResponseDTO createTask(TaskRequestDTO request, String userId) {
        // Verify user has access to the board
        verifyBoardAccess(request.getBoardId(), userId);

        // Set createdBy to current user
        if (request.getPosition() == null) {
            List<Task> existingTasks = taskRepository.findByColumnIdOrderByPositionAsc(request.getColumnId());
            request.setPosition(existingTasks.size());
        }

        Task task = taskMapper.toEntity(request);
        task.setCreatedBy(userId); // Set the creator
        Task saved = taskRepository.save(task);
        return taskMapper.toResponse(saved);
    }

    public TaskResponseDTO getTaskById(String id, String userId) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));

        // Verify user has access to the board
        verifyBoardAccess(task.getBoardId(), userId);

        return taskMapper.toResponse(task);
    }

    public List<TaskResponseDTO> getTasksByBoardId(String boardId, String userId) {
        // Verify user has access to the board
        verifyBoardAccess(boardId, userId);

        return taskRepository.findByBoardIdOrderByPositionAsc(boardId)
                .stream()
                .map(taskMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<TaskResponseDTO> getTasksByColumnId(String columnId, String userId) {
        // Get first task to verify board access
        List<Task> tasks = taskRepository.findByColumnIdOrderByPositionAsc(columnId);
        if (!tasks.isEmpty()) {
            verifyBoardAccess(tasks.get(0).getBoardId(), userId);
        }

        return tasks.stream()
                .map(taskMapper::toResponse)
                .collect(Collectors.toList());
    }

    public TaskResponseDTO updateTask(String id, TaskRequestDTO request, String userId) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));

        // Verify user has access to the board
        verifyBoardAccess(task.getBoardId(), userId);

        taskMapper.updateEntityFromDTO(task, request);
        Task updated = taskRepository.save(task);
        return taskMapper.toResponse(updated);
    }

    @Transactional
    public TaskResponseDTO moveTask(String id, TaskMoveDTO moveRequest, String userId) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));

        // Verify user has access to the board
        verifyBoardAccess(task.getBoardId(), userId);

        String oldColumnId = task.getColumnId();
        String newColumnId = moveRequest.getTargetColumnId();

        // If moving to different column
        if (!oldColumnId.equals(newColumnId)) {
            // Remove from old column (adjust positions)
            List<Task> oldColumnTasks = taskRepository.findByColumnIdOrderByPositionAsc(oldColumnId);
            oldColumnTasks.stream()
                    .filter(t -> t.getPosition() > task.getPosition())
                    .forEach(t -> {
                        t.setPosition(t.getPosition() - 1);
                        taskRepository.save(t);
                    });

            // Add to new column (adjust positions)
            List<Task> newColumnTasks = taskRepository.findByColumnIdOrderByPositionAsc(newColumnId);
            newColumnTasks.stream()
                    .filter(t -> t.getPosition() >= moveRequest.getPosition())
                    .forEach(t -> {
                        t.setPosition(t.getPosition() + 1);
                        taskRepository.save(t);
                    });

            task.setColumnId(newColumnId);
        } else {
            // Moving within same column
            List<Task> columnTasks = taskRepository.findByColumnIdOrderByPositionAsc(oldColumnId);
            int oldPosition = task.getPosition();
            int newPosition = moveRequest.getPosition();

            if (oldPosition < newPosition) {
                // Moving down
                columnTasks.stream()
                        .filter(t -> t.getPosition() > oldPosition && t.getPosition() <= newPosition)
                        .forEach(t -> {
                            t.setPosition(t.getPosition() - 1);
                            taskRepository.save(t);
                        });
            } else if (oldPosition > newPosition) {
                // Moving up
                columnTasks.stream()
                        .filter(t -> t.getPosition() >= newPosition && t.getPosition() < oldPosition)
                        .forEach(t -> {
                            t.setPosition(t.getPosition() + 1);
                            taskRepository.save(t);
                        });
            }
        }

        task.setPosition(moveRequest.getPosition());
        Task moved = taskRepository.save(task);
        return taskMapper.toResponse(moved);
    }

    @Transactional
    public void deleteTask(String id, String userId) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));

        // Verify user has access to the board
        verifyBoardAccess(task.getBoardId(), userId);

        // Adjust positions of remaining tasks
        List<Task> remainingTasks = taskRepository.findByColumnIdOrderByPositionAsc(task.getColumnId());
        remainingTasks.stream()
                .filter(t -> t.getPosition() > task.getPosition())
                .forEach(t -> {
                    t.setPosition(t.getPosition() - 1);
                    taskRepository.save(t);
                });

        taskRepository.deleteById(id);
    }

    // Helper method to verify user has access to board
    private void verifyBoardAccess(String boardId, String userId) {
        Board board = boardRepository.findById(boardId)
                .orElseThrow(() -> new RuntimeException("Board not found"));

        if (!board.getOwnerId().equals(userId) && !board.getMemberIds().contains(userId)) {
            throw new RuntimeException("You don't have permission to access this board");
        }
    }
}