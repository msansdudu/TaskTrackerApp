package ru.chebotareva.taskTimeTracker.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import ru.chebotareva.taskTimeTracker.model.TaskStatus;

@Data
public class TaskStatusUpdateRequest {
    @NotNull(message = "Status is required")
    private TaskStatus status;
}
