package ru.chebotareva.taskTimeTracker.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.chebotareva.taskTimeTracker.dto.TaskCreateRequest;
import ru.chebotareva.taskTimeTracker.dto.TaskResponse;
import ru.chebotareva.taskTimeTracker.dto.TaskStatusUpdateRequest;
import ru.chebotareva.taskTimeTracker.exception.ResourceNotFoundException;
import ru.chebotareva.taskTimeTracker.mapper.TaskMapper;
import ru.chebotareva.taskTimeTracker.model.Task;
import ru.chebotareva.taskTimeTracker.model.TaskStatus;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskMapper taskMapper;

    @InjectMocks
    private TaskService taskService;

    private Task mockTask;

    @BeforeEach
    void setUp() {
        mockTask = new Task();
        mockTask.setId(1L);
        mockTask.setTitle("Test Title");
        mockTask.setDescription("Test Description");
        mockTask.setStatus(TaskStatus.NEW);
    }

    @Test
    void createTask_ShouldReturnTaskResponse() {
        TaskCreateRequest request = new TaskCreateRequest();
        request.setTitle("Test Title");
        request.setDescription("Test Description");

        doAnswer(invocation -> {
            Task task = invocation.getArgument(0);
            task.setId(1L);
            return null;
        }).when(taskMapper).insert(any(Task.class));

        TaskResponse response = taskService.createTask(request);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Test Title", response.getTitle());
        assertEquals(TaskStatus.NEW, response.getStatus());
        verify(taskMapper, times(1)).insert(any(Task.class));
    }

    @Test
    void getTaskById_ShouldReturnTaskResponse_WhenTaskExists() {
        when(taskMapper.findById(1L)).thenReturn(Optional.of(mockTask));

        TaskResponse response = taskService.getTaskById(1L);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        verify(taskMapper, times(1)).findById(1L);
    }

    @Test
    void getTaskById_ShouldThrowException_WhenTaskDoesNotExist() {
        when(taskMapper.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> taskService.getTaskById(1L));
        verify(taskMapper, times(1)).findById(1L);
    }

    @Test
    void updateTaskStatus_ShouldUpdateAndReturnResponse() {
        when(taskMapper.findById(1L)).thenReturn(Optional.of(mockTask));
        
        TaskStatusUpdateRequest request = new TaskStatusUpdateRequest();
        request.setStatus(TaskStatus.DONE);

        TaskResponse response = taskService.updateTaskStatus(1L, request);

        assertNotNull(response);
        assertEquals(TaskStatus.DONE, response.getStatus());
        verify(taskMapper, times(1)).updateStatus(1L, TaskStatus.DONE);
    }
}
