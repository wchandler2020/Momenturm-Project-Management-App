package com.example.Momentum_Backend.DTOs;

import com.example.Momentum_Backend.models.Column;
import org.springframework.stereotype.Component;

@Component
public class ColumnMapper {
    public Column toEntity(ColumnRequestDTO dto) {
        if (dto == null) {
            return null;
        }

        return Column.builder()
                .boardId(dto.getBoardId())
                .name(dto.getName())
                .position(dto.getPosition())
                .color(dto.getColor())
                .taskLimit(dto.getTaskLimit())
                .build();
    }

    public ColumnResponseDTO toResponse(Column column) {
        if (column == null) {
            return null;
        }

        return ColumnResponseDTO.builder()
                .id(column.getId())
                .boardId(column.getBoardId())
                .name(column.getName())
                .position(column.getPosition())
                .color(column.getColor())
                .taskLimit(column.getTaskLimit())
                .createdAt(column.getCreatedAt())
                .build();
    }

    public void updateEntityFromDTO(Column column, ColumnRequestDTO dto) {
        if (dto.getName() != null) {
            column.setName(dto.getName());
        }
        if (dto.getPosition() != null) {
            column.setPosition(dto.getPosition());
        }
        if (dto.getColor() != null) {
            column.setColor(dto.getColor());
        }
        if (dto.getTaskLimit() != null) {
            column.setTaskLimit(dto.getTaskLimit());
        }
    }
}
