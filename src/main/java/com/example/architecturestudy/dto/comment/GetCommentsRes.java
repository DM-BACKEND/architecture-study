package com.example.architecturestudy.dto.comment;

import com.example.architecturestudy.entity.CommentEntity;

import java.time.LocalDateTime;
import java.util.List;

public record GetCommentsRes(
        List<Comment> comments
) {

    public static GetCommentsRes from(List<CommentEntity> entities) {
        List<Comment> comments = entities.stream()
                .map(Comment::from)
                .toList();
        return new GetCommentsRes(comments);
    }

    public record Comment(
            Long id,
            String content,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {
        public static Comment from(CommentEntity comment) {
            return new Comment(
                    comment.getId(),
                    comment.getContent(),
                    comment.getCreatedAt(),
                    comment.getUpdatedAt()
            );
        }
    }
}
