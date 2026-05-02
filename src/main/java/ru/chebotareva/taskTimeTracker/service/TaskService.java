package ru.chebotareva.taskTimeTracker.service;

import org.springframework.stereotype.Service;
import ru.chebotareva.taskTimeTracker.dto.TaskCreateRequest;
import ru.chebotareva.taskTimeTracker.dto.TaskResponse;
import ru.chebotareva.taskTimeTracker.dto.TaskStatusUpdateRequest;
import ru.chebotareva.taskTimeTracker.exception.ResourceNotFoundException;
import ru.chebotareva.taskTimeTracker.mapper.TaskMapper;
import ru.chebotareva.taskTimeTracker.model.Task;
import ru.chebotareva.taskTimeTracker.model.TaskStatus;

@Service
public class TaskService {

    private final TaskMapper taskMapper;

    public TaskService(TaskMapper taskMapper) {
        this.taskMapper = taskMapper;
    }

    public TaskResponse createTask(TaskCreateRequest request) {
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(TaskStatus.NEW);

        taskMapper.insert(task);

        return mapToResponse(task);
    }

    public TaskResponse getTaskById(Long id) {
        Task task = taskMapper.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        return mapToResponse(task);
    }

    public TaskResponse updateTaskStatus(Long id, TaskStatusUpdateRequest request) {
        Task task = taskMapper.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        
        taskMapper.updateStatus(id, request.getStatus());
        task.setStatus(request.getStatus());

        return mapToResponse(task);
    }

    private TaskResponse mapToResponse(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus()
        );
    }
}
