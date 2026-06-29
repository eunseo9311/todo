package com.example.todo.dto;

import com.example.todo.domain.Task;
import java.time.LocalDateTime;

public record TaskResponse(
        Long id,
        String title,
        boolean completed,
        LocalDateTime createdAt
) {
    public static TaskResponse from(Task task){
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.isCompleted(),
                task.getCreatedAt()
        );
    }
}
