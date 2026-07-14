package com.example.myapp.application.port.in;

import com.example.myapp.domain.model.Task;
import com.example.myapp.domain.model.TaskStatus;

import java.util.List;
import java.util.UUID;

/**
 * Inbound port: everything the "outside world" (web controllers, CLI, messaging
 * consumers, etc.) can ask the application core to do. Adapters depend on this,
 * never the other way around.
 */
public interface TaskUseCase {

    Task createTask(String title, String description);

    Task getTask(UUID id);

    List<Task> listTasks();

    Task updateTask(UUID id, String title, String description);

    Task changeStatus(UUID id, TaskStatus status);

    void deleteTask(UUID id);
}
