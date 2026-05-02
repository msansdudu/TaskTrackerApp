package ru.chebotareva.taskTimeTracker.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TimeRecordCreateRequest {
    @NotNull(message = "Task ID is required")
    private Long taskId;
    
    @NotNull(message = "Start time is required")
    private LocalDateTime startTime;
    
    @NotNull(message = "End time is required")
    private LocalDateTime endTime;
    
    private String workDescription;
}
