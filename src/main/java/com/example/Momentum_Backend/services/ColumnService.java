package com.example.Momentum_Backend.services;

import com.example.Momentum_Backend.DTOs.ColumnMapper;
import com.example.Momentum_Backend.DTOs.ColumnRequestDTO;
import com.example.Momentum_Backend.DTOs.ColumnResponseDTO;
import com.example.Momentum_Backend.models.Board;
import com.example.Momentum_Backend.models.Column;
import com.example.Momentum_Backend.models.User;
import com.example.Momentum_Backend.respositories.BoardRepository;
import com.example.Momentum_Backend.respositories.ColumnRepository;
import com.example.Momentum_Backend.respositories.TaskRepository;
import com.example.Momentum_Backend.respositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ColumnService {
    private final ColumnRepository columnRepository;
    private final BoardRepository boardRepository;
    private final TaskRepository taskRepository;
    private final ColumnMapper columnMapper;
    private final UserRepository userRepository;

    public ColumnResponseDTO createColumn(ColumnRequestDTO request, String userId) {
        // Verify user has access to board
        Board board = boardRepository.findById(request.getBoardId())
                .orElseThrow(() -> new RuntimeException("Board not found"));

        if (!board.getOwnerId().equals(userId) && !board.getMemberIds().contains(userId)) {
            throw new RuntimeException("You don't have permission to add columns to this board");
        }

        // If position not provided, add to end
        if (request.getPosition() == null) {
            List<Column> existingColumns = columnRepository.findByBoardIdOrderByPositionAsc(request.getBoardId());
            request.setPosition(existingColumns.size());
        }

        Column column = columnMapper.toEntity(request);
        Column saved = columnRepository.save(column);
        return columnMapper.toResponse(saved);
    }

    public ColumnResponseDTO getColumnById(String id, String userId) {
        Column column = columnRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Column not found with id: " + id));

        // Verify user has access to board
        Board board = boardRepository.findById(column.getBoardId())
                .orElseThrow(() -> new RuntimeException("Board not found"));

        if (!board.getOwnerId().equals(userId) && !board.getMemberIds().contains(userId)) {
            throw new RuntimeException("You don't have permission to access this column");
        }

        return columnMapper.toResponse(column);
    }

    public List<ColumnResponseDTO> getColumnsByBoardId(String boardId, String userId) {
        // Verify user has access to board
        Board board = boardRepository.findById(boardId)
                .orElseThrow(() -> new RuntimeException("Board not found"));

        if (!board.getOwnerId().equals(userId) && !board.getMemberIds().contains(userId)) {
            throw new RuntimeException("You don't have permission to access this board");
        }

        return columnRepository.findByBoardIdOrderByPositionAsc(boardId)
                .stream()
                .map(columnMapper::toResponse)
                .collect(Collectors.toList());
    }

    public ColumnResponseDTO updateColumn(String id, ColumnRequestDTO request, String userId) {
        Column column = columnRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Column not found with id: " + id));

        // Verify user has access to board
        Board board = boardRepository.findById(column.getBoardId())
                .orElseThrow(() -> new RuntimeException("Board not found"));

        if (!board.getOwnerId().equals(userId) && !board.getMemberIds().contains(userId)) {
            throw new RuntimeException("You don't have permission to update this column");
        }

        columnMapper.updateEntityFromDTO(column, request);
        Column updated = columnRepository.save(column);
        return columnMapper.toResponse(updated);
    }

    @Transactional
    public void deleteColumn(String id, String userId) {
        Column column = columnRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Column not found with id: " + id));

        // Verify user has access to board
        Board board = boardRepository.findById(column.getBoardId())
                .orElseThrow(() -> new RuntimeException("Board not found"));

        if (!board.getOwnerId().equals(userId) && !board.getMemberIds().contains(userId)) {
            throw new RuntimeException("You don't have permission to delete this column");
        }

        // Delete all tasks in this column
        taskRepository.deleteByColumnId(id);

        // Adjust positions of remaining columns
        List<Column> remainingColumns = columnRepository.findByBoardIdOrderByPositionAsc(column.getBoardId());
        remainingColumns.stream()
                .filter(c -> c.getPosition() > column.getPosition())
                .forEach(c -> {
                    c.setPosition(c.getPosition() - 1);
                    columnRepository.save(c);
                });

        columnRepository.deleteById(id);
    }


}
