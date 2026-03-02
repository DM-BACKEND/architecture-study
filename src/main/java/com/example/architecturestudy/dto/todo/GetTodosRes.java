package com.example.architecturestudy.dto.todo;

import com.example.architecturestudy.entity.TagEntity;
import com.example.architecturestudy.entity.TodoEntity;
import com.example.architecturestudy.entity.TodoTagEntity;
import com.example.architecturestudy.entity.enums.TodoStatus;

import java.time.LocalDateTime;
import java.util.List;

public record GetTodosRes(
        List<Todo> todos
) {

    public record Todo(
            Long id,
            String title,
            String content,
            TodoStatus status,
            List<Tag> tags,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {
        public static Todo from(TodoEntity todo, List<TodoTagEntity> todoTags) {
            List<Tag> tags = todoTags.stream()
                    .map(todoTag -> Tag.from(todoTag.getTag()))
                    .toList();
            return new Todo(
                    todo.getId(),
                    todo.getTitle(),
                    todo.getContent(),
                    todo.getStatus(),
                    tags,
                    todo.getCreatedAt(),
                        todo.getUpdatedAt()
            );
        }
    }

    public record Tag(
            Long id,
            String name,
            String color
    ) {
        public static Tag from(TagEntity tag) {
            return new Tag(
                    tag.getId(),
                    tag.getName(),
                    tag.getColor()
            );
        }
    }
}
