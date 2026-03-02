package com.example.architecturestudy.dto.tag;

import com.example.architecturestudy.entity.TagEntity;

public record UpdateTagRes(
        Long id,
        String name,
        String color
) {
    public static UpdateTagRes from(TagEntity tag) {
        return new UpdateTagRes(
                tag.getId(),
                tag.getName(),
                tag.getColor()
        );
    }
}
