package com.example.architecturestudy.repository;

import com.example.architecturestudy.entity.TodoTagEntity;
import com.example.architecturestudy.entity.id.TodoTagId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoTagRepository extends JpaRepository<TodoTagEntity, TodoTagId> {
    void deleteByTagId(Long tagId);
}
