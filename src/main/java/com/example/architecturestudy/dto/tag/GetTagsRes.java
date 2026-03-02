package com.example.architecturestudy.dto.tag;

import com.example.architecturestudy.entity.TagEntity;

import java.time.LocalDateTime;
import java.util.List;

public record GetTagsRes(
        List<Tag> tags
) {
    public record Tag(
            Long id,
            String name,
            String color,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {
        public static Tag from(TagEntity tag) {
            return new Tag(
                    tag.getId(),
                    tag.getName(),
                    tag.getColor(),
                    tag.getCreatedAt(),
                    tag.getUpdatedAt()
            );
        }
    }
}
