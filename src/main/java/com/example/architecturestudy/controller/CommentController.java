package com.example.architecturestudy.controller;

import com.example.architecturestudy.dto.comment.GetCommentsRes;
import com.example.architecturestudy.dto.comment.SaveCommentReq;
import com.example.architecturestudy.dto.comment.SaveCommentRes;
import com.example.architecturestudy.dto.comment.UpdateCommentReq;
import com.example.architecturestudy.dto.comment.UpdateCommentRes;
import com.example.architecturestudy.service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @PostMapping("/todos/{todoId}/comments")
    public ResponseEntity<SaveCommentRes> saveComment(@PathVariable Long todoId, @RequestBody @Valid SaveCommentReq req) {
        return ResponseEntity.ok(commentService.saveComment(todoId, req));
    }

    @GetMapping("/todos/{todoId}/comments")
    public ResponseEntity<GetCommentsRes> getComments(@PathVariable Long todoId) {
        return ResponseEntity.ok(commentService.getComments(todoId));
    }

    @PatchMapping("/comments/{commentId}")
    public ResponseEntity<UpdateCommentRes> updateComment(@PathVariable Long commentId, @RequestBody @Valid UpdateCommentReq req) {
        return ResponseEntity.ok(commentService.updateComment(commentId, req));
    }

    @DeleteMapping("/comments/{commentId}")
    public ResponseEntity<Void> deleteComment(@PathVariable Long commentId) {
        commentService.deleteComment(commentId);
        return ResponseEntity.noContent().build();
    }
}
