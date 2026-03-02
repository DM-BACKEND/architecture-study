package com.example.architecturestudy.entity;

import com.example.architecturestudy.entity.id.TodoTagId;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@IdClass(TodoTagId.class)
public class TodoTagEntity {

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tag_id", nullable = false)
    private TagEntity tag;

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "todo_id", nullable = false)
    private TodoEntity todo;

    @Builder
    public TodoTagEntity(TagEntity tag, TodoEntity todo) {
        this.tag = tag;
        this.todo = todo;
    }
}
