package com.example.myapp.application.service;

import com.example.myapp.application.port.in.TaskUseCase;
import com.example.myapp.application.port.out.TaskRepositoryPort;
import com.example.myapp.domain.exception.TaskNotFoundException;
import com.example.myapp.domain.model.Task;
import com.example.myapp.domain.model.TaskStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class TaskService implements TaskUseCase {

    private final TaskRepositoryPort taskRepository;

    public TaskService(TaskRepositoryPort taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public Task createTask(String title, String description) {
        Task task = Task.createNew(title, description);
        return taskRepository.save(task);
    }

    @Override
    @Transactional(readOnly = true)
    public Task getTask(UUID id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Task> listTasks() {
        return taskRepository.findAll();
    }

    @Override
    public Task updateTask(UUID id, String title, String description) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
        task.rename(title);
        task.updateDescription(description);
        return taskRepository.save(task);
    }

    @Override
    public Task changeStatus(UUID id, TaskStatus status) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
        task.changeStatus(status);
        return taskRepository.save(task);
    }

    @Override
    public void deleteTask(UUID id) {
        if (!taskRepository.existsById(id)) {
            throw new TaskNotFoundException(id);
        }
        taskRepository.deleteById(id);
    }
}
