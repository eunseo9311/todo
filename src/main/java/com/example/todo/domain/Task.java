package com.example.todo.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;

@Entity
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private boolean completed;
    private LocalDateTime createdAt;

    protected Task(){
    }

    public Task(String title){
        this.title = title;
        this.completed = false;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId(){
        return id;
    }

    public String getTitle(){
        return title;
    }

    public boolean isCompleted(){
        return completed;
    }

    public LocalDateTime getCreatedAt(){
        return createdAt;
    }

    public void updateTitle(String title){
        this.title = title;
    }

    public void complete() {
        this.completed = true;
    }
}
