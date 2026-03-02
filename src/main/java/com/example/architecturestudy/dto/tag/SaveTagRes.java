package com.example.architecturestudy.dto.tag;

import com.example.architecturestudy.entity.TagEntity;

public record SaveTagRes(
        Long id,
        String name,
        String color
) {
    public static SaveTagRes from(TagEntity tag) {
        return new SaveTagRes(
                tag.getId(),
                tag.getName(),
                tag.getColor()
        );
    }
}
