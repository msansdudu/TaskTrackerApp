package ru.chebotareva.taskTimeTracker.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TaskCreateRequest {
    @NotBlank(message = "Title is required")
    private String title;
    
    private String description;
}
