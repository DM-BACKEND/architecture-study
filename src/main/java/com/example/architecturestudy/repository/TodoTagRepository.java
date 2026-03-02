package com.example.architecturestudy.repository;

import com.example.architecturestudy.entity.TodoTagEntity;
import com.example.architecturestudy.entity.id.TodoTagId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TodoTagRepository extends JpaRepository<TodoTagEntity, TodoTagId> {
    List<TodoTagEntity> findByTodoId(Long todoId);
    void deleteByTagId(Long tagId);
    void deleteByTodoIdAndTagId(Long todoId, Long tagId);
}
