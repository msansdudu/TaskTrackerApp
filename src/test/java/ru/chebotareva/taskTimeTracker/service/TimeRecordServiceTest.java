package ru.chebotareva.taskTimeTracker.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.chebotareva.taskTimeTracker.dto.TimeRecordCreateRequest;
import ru.chebotareva.taskTimeTracker.dto.TimeRecordResponse;
import ru.chebotareva.taskTimeTracker.mapper.TaskMapper;
import ru.chebotareva.taskTimeTracker.mapper.TimeRecordMapper;
import ru.chebotareva.taskTimeTracker.mapper.UserMapper;
import ru.chebotareva.taskTimeTracker.model.Task;
import ru.chebotareva.taskTimeTracker.model.TimeRecord;
import ru.chebotareva.taskTimeTracker.model.User;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TimeRecordServiceTest {

    @Mock
    private TimeRecordMapper timeRecordMapper;
    @Mock
    private TaskMapper taskMapper;
    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private TimeRecordService timeRecordService;

    private User mockUser;
    private Task mockTask;

    @BeforeEach
    void setUp() {
        mockUser = new User(1L, "intern", "password");
        mockTask = new Task();
        mockTask.setId(1L);
    }

    @Test
    void createTimeRecord_ShouldReturnResponse() {
        TimeRecordCreateRequest request = new TimeRecordCreateRequest();
        request.setTaskId(1L);
        request.setStartTime(LocalDateTime.now().minusHours(2));
        request.setEndTime(LocalDateTime.now());
        request.setWorkDescription("Worked on API");

        when(userMapper.findByUsername("intern")).thenReturn(Optional.of(mockUser));
        when(taskMapper.findById(1L)).thenReturn(Optional.of(mockTask));

        doAnswer(invocation -> {
            TimeRecord record = invocation.getArgument(0);
            record.setId(10L);
            return null;
        }).when(timeRecordMapper).insert(any(TimeRecord.class));

        TimeRecordResponse response = timeRecordService.createTimeRecord("intern", request);

        assertNotNull(response);
        assertEquals(10L, response.getId());
        assertEquals(1L, response.getEmployeeId());
        assertEquals(1L, response.getTaskId());
        assertEquals("Worked on API", response.getWorkDescription());
        verify(timeRecordMapper, times(1)).insert(any(TimeRecord.class));
    }

    @Test
    void getEmployeeTimeRecords_ShouldReturnList() {
        LocalDateTime start = LocalDateTime.now().minusDays(1);
        LocalDateTime end = LocalDateTime.now();

        TimeRecord record = new TimeRecord(1L, 1L, 1L, start, end, "Test");
        when(timeRecordMapper.findByEmployeeIdAndPeriod(1L, start, end))
                .thenReturn(Collections.singletonList(record));

        List<TimeRecordResponse> responses = timeRecordService.getEmployeeTimeRecords(1L, start, end);

        assertNotNull(responses);
        assertEquals(1, responses.size());
        assertEquals(1L, responses.get(0).getId());
    }
}
