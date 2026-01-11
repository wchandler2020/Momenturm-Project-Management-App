package com.example.Momentum_Backend.DTOs;

import com.example.Momentum_Backend.models.Board;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
public class BoardMapper {
    public Board toEntity(BoardRequestDTO dto, String ownerId) {
        if (dto == null) {
            return null;
        }

        return Board.builder()
                .ownerId(ownerId)
                .title(dto.getTitle())
                .description(dto.getDescription())
                .backgroundColor(dto.getBackgroundColor())
                .coverImage(dto.getCoverImage())
                .memberIds(dto.getMemberIds() != null ? dto.getMemberIds() : new ArrayList<>())
                .build();
    }

    public BoardResponseDTO toResponse(Board board) {
        if (board == null) {
            return null;
        }

        return BoardResponseDTO.builder()
                .id(board.getId())
                .ownerId(board.getOwnerId())
                .title(board.getTitle())
                .description(board.getDescription())
                .backgroundColor(board.getBackgroundColor())
                .coverImage(board.getCoverImage())
                .memberIds(board.getMemberIds())
                .createdAt(board.getCreatedAt())
                .updatedAt(board.getUpdatedAt())
                .build();
    }

    public void updateEntityFromDTO(Board board, BoardRequestDTO dto) {
        if (dto.getTitle() != null) {
            board.setTitle(dto.getTitle());
        }
        if (dto.getDescription() != null) {
            board.setDescription(dto.getDescription());
        }
        if (dto.getBackgroundColor() != null) {
            board.setBackgroundColor(dto.getBackgroundColor());
        }
        if (dto.getCoverImage() != null) {
            board.setCoverImage(dto.getCoverImage());
        }
        if (dto.getMemberIds() != null) {
            board.setMemberIds(dto.getMemberIds());
        }
    }
}
