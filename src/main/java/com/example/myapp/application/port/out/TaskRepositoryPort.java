package com.example.myapp.application.port.out;

import com.example.myapp.domain.model.Task;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Outbound port: what the application core needs from persistence,
 * expressed purely in domain terms. Implemented by an infrastructure adapter
 * (e.g. JPA), so the core never depends on JPA/Postgres directly.
 */
public interface TaskRepositoryPort {

    Task save(Task task);

    Optional<Task> findById(UUID id);

    List<Task> findAll();

    void deleteById(UUID id);

    boolean existsById(UUID id);
}
