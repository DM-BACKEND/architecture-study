package com.example.architecturestudy.dto.comment;

import com.example.architecturestudy.entity.CommentEntity;

import java.time.LocalDateTime;

public record UpdateCommentRes(
        Long id,
        String content,
        LocalDateTime updatedAt
) {
    public static UpdateCommentRes from(CommentEntity comment) {
        return new UpdateCommentRes(
                comment.getId(),
                comment.getContent(),
                comment.getUpdatedAt()
        );
    }
}
