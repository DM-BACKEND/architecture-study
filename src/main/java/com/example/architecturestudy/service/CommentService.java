package com.example.architecturestudy.service;

import com.example.architecturestudy.dto.comment.GetCommentsRes;
import com.example.architecturestudy.dto.comment.SaveCommentReq;
import com.example.architecturestudy.dto.comment.SaveCommentRes;
import com.example.architecturestudy.dto.comment.UpdateCommentReq;
import com.example.architecturestudy.dto.comment.UpdateCommentRes;
import com.example.architecturestudy.entity.CommentEntity;
import com.example.architecturestudy.entity.TodoEntity;
import com.example.architecturestudy.repository.CommentRepository;
import com.example.architecturestudy.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CommentService {

    private final CommentRepository commentRepository;
    private final TodoRepository todoRepository;

    @Transactional
    public SaveCommentRes saveComment(Long todoId, SaveCommentReq req) {
        TodoEntity todo = todoRepository.findById(todoId)
                .orElseThrow(() -> new IllegalArgumentException("엔티티를 발견할 수 없습니다."));
        CommentEntity comment = commentRepository.save(req.toEntity(todo));
        return SaveCommentRes.from(comment);
    }

    public GetCommentsRes getComments(Long todoId) {
        return GetCommentsRes.from(commentRepository.findByTodoIdOrderByCreatedAtDesc(todoId));
    }

    @Transactional
    public UpdateCommentRes updateComment(Long commentId, UpdateCommentReq req) {
        CommentEntity comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new IllegalArgumentException("엔티티를 발견할 수 없습니다."));
        comment.updateContent(req.content());
        return UpdateCommentRes.from(comment);
    }

    @Transactional
    public void deleteComment(Long commentId) {
        CommentEntity comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new IllegalArgumentException("엔티티를 발견할 수 없습니다."));
        commentRepository.delete(comment);
    }
}
