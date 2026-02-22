package com.example.architecturestudy.dto.comment;

import com.example.architecturestudy.entity.CommentEntity;
import com.example.architecturestudy.entity.TodoEntity;
import jakarta.validation.constraints.Size;

public record SaveCommentReq(
        @Size(max = 500, message = "댓글은 500자 이하여야 합니다.")
        String content
) {
    public CommentEntity toEntity(TodoEntity todo) {
        return CommentEntity.builder()
                .content(content)
                .todo(todo)
                .build();
    }
}
