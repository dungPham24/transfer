package com.example.myapp.domain.model;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/**
 * Core domain entity. Deliberately free of JPA / Spring annotations —
 * this is the "hexagon" center and must not depend on infrastructure.
 */
public class Task {

    private final UUID id;
    private String title;
    private String description;
    private TaskStatus status;
    private final Instant createdAt;
    private Instant updatedAt;

    private Task(UUID id, String title, String description, TaskStatus status,
                 Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static Task createNew(String title, String description) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Task title must not be blank");
        }
        Instant now = Instant.now();
        return new Task(UUID.randomUUID(), title, description, TaskStatus.TODO, now, now);
    }

    public static Task rehydrate(UUID id, String title, String description, TaskStatus status,
                                  Instant createdAt, Instant updatedAt) {
        return new Task(id, title, description, status, createdAt, updatedAt);
    }

    public void rename(String newTitle) {
        if (newTitle == null || newTitle.isBlank()) {
            throw new IllegalArgumentException("Task title must not be blank");
        }
        this.title = newTitle;
        this.updatedAt = Instant.now();
    }

    public void updateDescription(String description) {
        this.description = description;
        this.updatedAt = Instant.now();
    }

    public void changeStatus(TaskStatus newStatus) {
        this.status = Objects.requireNonNull(newStatus, "status must not be null");
        this.updatedAt = Instant.now();
    }

    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
