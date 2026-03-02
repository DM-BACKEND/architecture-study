package com.example.architecturestudy.repository;

import com.example.architecturestudy.entity.CommentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<CommentEntity, Long> {

    List<CommentEntity> findByTodoIdOrderByCreatedAtDesc(Long todoId);

    void deleteByTodoId(Long todoId);
}
