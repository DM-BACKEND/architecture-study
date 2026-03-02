package com.example.architecturestudy.controller;

import com.example.architecturestudy.dto.todo.GetTodoRes;
import com.example.architecturestudy.dto.todo.GetTodosRes;
import com.example.architecturestudy.dto.todo.SaveTodoReq;
import com.example.architecturestudy.dto.todo.SaveTodoRes;
import com.example.architecturestudy.dto.todo.UpdateTodoReq;
import com.example.architecturestudy.dto.todo.UpdateTodoRes;
import com.example.architecturestudy.dto.todo.UpdateTodoStatusReq;
import com.example.architecturestudy.dto.todo.UpdateTodoStatusRes;
import com.example.architecturestudy.service.TodoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class TodoController {

    private final TodoService todoService;

    @PostMapping("/todos")
    public ResponseEntity<SaveTodoRes> saveTodo(@RequestBody @Valid SaveTodoReq req) {
        return ResponseEntity.ok(todoService.saveTodo(req));
    }

    @GetMapping("/todos")
    public ResponseEntity<GetTodosRes> getTodos() {
        return ResponseEntity.ok(todoService.getTodos());
    }

    @GetMapping("/todos/{id}")
    public ResponseEntity<GetTodoRes> getTodo(@PathVariable Long id) {
        return ResponseEntity.ok(todoService.getTodo(id));
    }

    @PatchMapping("/todos/{id}")
    public ResponseEntity<UpdateTodoRes> updateTodo(@PathVariable Long id, @RequestBody @Valid UpdateTodoReq req) {
        return ResponseEntity.ok(todoService.updateTodo(id, req));
    }

    @PatchMapping("/todos/{id}/status")
    public ResponseEntity<UpdateTodoStatusRes> updateTodoStatus(@PathVariable Long id, @RequestBody @Valid UpdateTodoStatusReq req) {
        return ResponseEntity.ok(todoService.updateTodoStatus(id, req));
    }

    @PostMapping("/todos/{todoId}/tags/{tagId}")
    public ResponseEntity<Void> addTagToTodo(@PathVariable Long todoId, @PathVariable Long tagId) {
        todoService.addTagToTodo(todoId, tagId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/todos/{todoId}/tags/{tagId}")
    public ResponseEntity<Void> removeTagFromTodo(@PathVariable Long todoId, @PathVariable Long tagId) {
        todoService.removeTagFromTodo(todoId, tagId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/todos/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
        return ResponseEntity.noContent().build();
    }
}
