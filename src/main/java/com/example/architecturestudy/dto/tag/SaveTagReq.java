package com.example.architecturestudy.dto.tag;

import com.example.architecturestudy.entity.TagEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SaveTagReq(
        @NotBlank(message = "태그 이름은 필수입니다.")
        @Size(max = 50, message = "태그 이름은 50자 이하여야 합니다.")
        String name,

        @NotBlank(message = "태그 색상은 필수입니다.")
        @Size(max = 50, message = "태그 색상은 50자 이하여야 합니다.")
        String color
) {
    public TagEntity toEntity() {
        return TagEntity.builder()
                .name(name)
                .color(color)
                .build();
    }
}
