package com.example.architecturestudy.controller;

import com.example.architecturestudy.dto.SaveCommentReq;
import com.example.architecturestudy.dto.SaveCommentRes;
import com.example.architecturestudy.service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @PostMapping("/todos/{todoId}/comments")
    public ResponseEntity<SaveCommentRes> save(@PathVariable Long todoId, @RequestBody @Valid SaveCommentReq req) {
        return ResponseEntity.ok(commentService.save(todoId, req));
    }
}
