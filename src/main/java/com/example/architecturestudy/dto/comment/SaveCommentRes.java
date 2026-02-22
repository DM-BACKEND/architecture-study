package com.example.architecturestudy.dto.comment;

import com.example.architecturestudy.entity.CommentEntity;

import java.time.LocalDateTime;

public record SaveCommentRes(
        Long id,
        String content,
        Long todoId,
        LocalDateTime createdAt
) {
    public static SaveCommentRes from(CommentEntity comment) {
        return new SaveCommentRes(
                comment.getId(),
                comment.getContent(),
                comment.getTodo().getId(),
                comment.getCreatedAt()
        );
    }
}
