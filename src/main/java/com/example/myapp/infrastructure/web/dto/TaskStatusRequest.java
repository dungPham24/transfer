package com.example.myapp.infrastructure.web.dto;

import com.example.myapp.domain.model.TaskStatus;
import jakarta.validation.constraints.NotNull;

public record TaskStatusRequest(
        @NotNull(message = "status must not be null")
        TaskStatus status
) {
}
