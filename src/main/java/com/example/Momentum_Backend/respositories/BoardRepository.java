package com.example.Momentum_Backend.respositories;

import com.example.Momentum_Backend.models.Board;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BoardRepository extends MongoRepository<Board,String> {
    List<Board> findByOwnerId(String ownerId);
    List<Board> findByOwnerIdOrMemberIdsContaining(String ownerId, String memberId);
}
