package com.example.architecturestudy.service;

import com.example.architecturestudy.dto.todo.GetTodoRes;
import com.example.architecturestudy.dto.todo.GetTodosRes;
import com.example.architecturestudy.dto.todo.SaveTodoReq;
import com.example.architecturestudy.dto.todo.SaveTodoRes;
import com.example.architecturestudy.dto.todo.UpdateTodoReq;
import com.example.architecturestudy.dto.todo.UpdateTodoRes;
import com.example.architecturestudy.dto.todo.UpdateTodoStatusReq;
import com.example.architecturestudy.dto.todo.UpdateTodoStatusRes;
import com.example.architecturestudy.entity.TodoEntity;
import com.example.architecturestudy.repository.CommentRepository;
import com.example.architecturestudy.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.data.domain.Sort;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TodoService {

    private final TodoRepository todoRepository;
    private final CommentRepository commentRepository;

    @Transactional
    public SaveTodoRes saveTodo(SaveTodoReq req) {
        TodoEntity todo = todoRepository.save(req.toEntity());
        return SaveTodoRes.from(todo);
    }

    public GetTodosRes getTodos() {
        List<GetTodosRes.Todo> todos = todoRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt")).stream()
                .map(GetTodosRes.Todo::from)
                .toList();
        return new GetTodosRes(todos);
    }

    public GetTodoRes getTodo(Long id) {
        TodoEntity todo = todoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("엔티티를 발견할 수 없습니다."));
        return GetTodoRes.from(todo);
    }

    @Transactional
    public UpdateTodoRes updateTodo(Long id, UpdateTodoReq req) {
        TodoEntity todo = todoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("엔티티를 발견할 수 없습니다."));
        todo.updateTitleAndContent(req.title(), req.content());
        return UpdateTodoRes.from(todo);
    }

    @Transactional
    public UpdateTodoStatusRes updateTodoStatus(Long id, UpdateTodoStatusReq req) {
        TodoEntity todo = todoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("엔티티를 발견할 수 없습니다."));
        todo.updateStatus(req.status());
        return UpdateTodoStatusRes.from(todo);
    }

    @Transactional
    public void deleteTodo(Long id) {
        TodoEntity todo = todoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("엔티티를 발견할 수 없습니다."));
        commentRepository.deleteByTodoId(todo.getId());
        todoRepository.delete(todo);
    }
}
