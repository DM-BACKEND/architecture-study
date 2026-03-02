package com.example.architecturestudy.dto.comment;

import jakarta.validation.constraints.Size;

public record UpdateCommentReq(
        @Size(max = 500, message = "댓글은 500자 이하여야 합니다.")
        String content
) {
}
