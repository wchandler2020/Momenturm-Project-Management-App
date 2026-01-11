package com.example.Momentum_Backend.services;

import com.example.Momentum_Backend.DTOs.BoardMapper;
import com.example.Momentum_Backend.DTOs.BoardRequestDTO;
import com.example.Momentum_Backend.DTOs.BoardResponseDTO;
import com.example.Momentum_Backend.models.Board;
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
public class BoardService {
    private final BoardRepository boardRepository;
    private final ColumnRepository columnRepository;
    private final TaskRepository taskRepository;
    private final BoardMapper boardMapper;
    private final UserRepository userRepository;

    public BoardResponseDTO createBoard(BoardRequestDTO request, String ownerId) {
        Board board = boardMapper.toEntity(request, ownerId);
        Board saved = boardRepository.save(board);
        return boardMapper.toResponse(saved);
    }

    public BoardResponseDTO getBoardById(String id, String userId) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Board not found with id: " + id));

        // Check if user has access (owner or member)
        if (!board.getOwnerId().equals(userId) && !board.getMemberIds().contains(userId)) {
            throw new RuntimeException("You don't have permission to access this board");
        }

        return boardMapper.toResponse(board);
    }

    public List<BoardResponseDTO> getUserBoards(String userId) {
        // Get boards where user is owner or member
        return boardRepository.findByOwnerIdOrMemberIdsContaining(userId, userId)
                .stream()
                .map(boardMapper::toResponse)
                .collect(Collectors.toList());
    }

    public BoardResponseDTO updateBoard(String id, BoardRequestDTO request, String userId) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Board not found with id: " + id));

        // Only owner can update board
        if (!board.getOwnerId().equals(userId)) {
            throw new RuntimeException("Only the board owner can update this board");
        }

        boardMapper.updateEntityFromDTO(board, request);
        Board updated = boardRepository.save(board);
        return boardMapper.toResponse(updated);
    }

    @Transactional
    public void deleteBoard(String id, String userId) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Board not found with id: " + id));

        // Only owner can delete board
        if (!board.getOwnerId().equals(userId)) {
            throw new RuntimeException("Only the board owner can delete this board");
        }

        // Delete all columns and tasks associated with this board
        columnRepository.deleteByBoardId(id);
        taskRepository.deleteByBoardId(id);
        boardRepository.deleteById(id);
    }

    private String getUserId(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return user.getId();
    }
}
