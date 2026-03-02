package com.example.architecturestudy.service;

import com.example.architecturestudy.dto.todo.GetTodoRes;
import com.example.architecturestudy.dto.todo.GetTodosRes;
import com.example.architecturestudy.dto.todo.SaveTodoReq;
import com.example.architecturestudy.dto.todo.SaveTodoRes;
import com.example.architecturestudy.dto.todo.UpdateTodoReq;
import com.example.architecturestudy.dto.todo.UpdateTodoRes;
import com.example.architecturestudy.dto.todo.UpdateTodoStatusReq;
import com.example.architecturestudy.dto.todo.UpdateTodoStatusRes;
import com.example.architecturestudy.entity.TagEntity;
import com.example.architecturestudy.entity.TodoEntity;
import com.example.architecturestudy.entity.TodoTagEntity;
import com.example.architecturestudy.repository.CommentRepository;
import com.example.architecturestudy.repository.TagRepository;
import com.example.architecturestudy.repository.TodoRepository;
import com.example.architecturestudy.repository.TodoTagRepository;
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
    private final TagRepository tagRepository;
    private final TodoTagRepository todoTagRepository;

    @Transactional
    public SaveTodoRes saveTodo(SaveTodoReq req) {
        TodoEntity todo = todoRepository.save(req.toEntity());

        // tag 연결
        if (req.tagIds() != null && !req.tagIds().isEmpty()) {
            List<TagEntity> tags = tagRepository.findAllById(req.tagIds());
            List<TodoTagEntity> todoTags = tags.stream()
                    .map(tag -> TodoTagEntity.builder().tag(tag).todo(todo).build())
                    .toList();
            todoTagRepository.saveAll(todoTags);
        }

        return SaveTodoRes.from(todo);
    }

    public GetTodosRes getTodos() {
        List<GetTodosRes.Todo> todos = todoRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt")).stream()
                .map(todo -> {
                    List<TodoTagEntity> todoTags = todoTagRepository.findByTodoId(todo.getId());
                    return GetTodosRes.Todo.from(todo, todoTags);
                })
                .toList();
        return new GetTodosRes(todos);
    }

    public GetTodoRes getTodo(Long id) {
        TodoEntity todo = todoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("엔티티를 발견할 수 없습니다."));
        List<TodoTagEntity> todoTags = todoTagRepository.findByTodoId(todo.getId());
        return GetTodoRes.from(todo, todoTags);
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
    public void addTagToTodo(Long todoId, Long tagId) {
        TodoEntity todo = todoRepository.findById(todoId)
                .orElseThrow(() -> new IllegalArgumentException("엔티티를 발견할 수 없습니다."));
        TagEntity tag = tagRepository.findById(tagId)
                .orElseThrow(() -> new IllegalArgumentException("엔티티를 발견할 수 없습니다."));
        todoTagRepository.save(TodoTagEntity.builder().todo(todo).tag(tag).build());
    }

    @Transactional
    public void removeTagFromTodo(Long todoId, Long tagId) {
        todoTagRepository.deleteByTodoIdAndTagId(todoId, tagId);
    }

    @Transactional
    public void deleteTodo(Long id) {
        TodoEntity todo = todoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("엔티티를 발견할 수 없습니다."));
        commentRepository.deleteByTodoId(todo.getId());
        todoRepository.delete(todo);
    }
}
