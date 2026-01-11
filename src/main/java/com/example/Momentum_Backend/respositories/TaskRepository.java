package com.example.Momentum_Backend.respositories;

import com.example.Momentum_Backend.models.Task;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends MongoRepository<Task,String> {
    List<Task> findByBoardIdOrderByPositionAsc(String boardId);
    List<Task> findByColumnIdOrderByPositionAsc(String columnId);
    List<Task> findByBoardIdAndColumnId(String boardId, String columnId);
    void deleteByBoardId(String boardId);
    void deleteByColumnId(String columnId);
}
