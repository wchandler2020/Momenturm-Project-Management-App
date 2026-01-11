package com.example.Momentum_Backend.respositories;

import com.example.Momentum_Backend.models.Column;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ColumnRepository extends MongoRepository<Column, String> {
    List<Column> findByBoardIdOrderByPositionAsc(String boardId);
    void deleteByBoardId(String boardId);
}
