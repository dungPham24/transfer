package com.example.myapp.infrastructure.web;

import com.example.myapp.application.port.in.TaskUseCase;
import com.example.myapp.domain.model.Task;
import com.example.myapp.infrastructure.web.dto.TaskRequest;
import com.example.myapp.infrastructure.web.dto.TaskResponse;
import com.example.myapp.infrastructure.web.dto.TaskStatusRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/tasks")
@Tag(name = "Tasks", description = "Task management endpoints")
public class TaskController {

    private final TaskUseCase taskUseCase;

    public TaskController(TaskUseCase taskUseCase) {
        this.taskUseCase = taskUseCase;
    }

    @PostMapping
    @Operation(summary = "Create a new task")
    public ResponseEntity<TaskResponse> create(@Valid @RequestBody TaskRequest request) {
        Task task = taskUseCase.createTask(request.title(), request.description());
        TaskResponse body = TaskResponse.fromDomain(task);
        return ResponseEntity.created(URI.create("/api/v1/tasks/" + task.getId())).body(body);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a task by id")
    public TaskResponse get(@PathVariable UUID id) {
        return TaskResponse.fromDomain(taskUseCase.getTask(id));
    }

    @GetMapping
    @Operation(summary = "List all tasks")
    public List<TaskResponse> list() {
        return taskUseCase.listTasks().stream().map(TaskResponse::fromDomain).toList();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update task title/description")
    public TaskResponse update(@PathVariable UUID id, @Valid @RequestBody TaskRequest request) {
        Task task = taskUseCase.updateTask(id, request.title(), request.description());
        return TaskResponse.fromDomain(task);
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Change task status")
    public TaskResponse changeStatus(@PathVariable UUID id, @Valid @RequestBody TaskStatusRequest request) {
        Task task = taskUseCase.changeStatus(id, request.status());
        return TaskResponse.fromDomain(task);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a task")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        taskUseCase.deleteTask(id);
    }
}
