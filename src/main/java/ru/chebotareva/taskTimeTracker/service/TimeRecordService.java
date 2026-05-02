package ru.chebotareva.taskTimeTracker.service;

import org.springframework.stereotype.Service;
import ru.chebotareva.taskTimeTracker.dto.TimeRecordCreateRequest;
import ru.chebotareva.taskTimeTracker.dto.TimeRecordResponse;
import ru.chebotareva.taskTimeTracker.exception.ResourceNotFoundException;
import ru.chebotareva.taskTimeTracker.mapper.TaskMapper;
import ru.chebotareva.taskTimeTracker.mapper.TimeRecordMapper;
import ru.chebotareva.taskTimeTracker.mapper.UserMapper;
import ru.chebotareva.taskTimeTracker.model.TimeRecord;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TimeRecordService {

    private final TimeRecordMapper timeRecordMapper;
    private final TaskMapper taskMapper;
    private final UserMapper userMapper;

    public TimeRecordService(TimeRecordMapper timeRecordMapper, TaskMapper taskMapper, UserMapper userMapper) {
        this.timeRecordMapper = timeRecordMapper;
        this.taskMapper = taskMapper;
        this.userMapper = userMapper;
    }

    public TimeRecordResponse createTimeRecord(String username, TimeRecordCreateRequest request) {
        Long employeeId = userMapper.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + username))
                .getId();

        taskMapper.findById(request.getTaskId())
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + request.getTaskId()));

        TimeRecord timeRecord = new TimeRecord();
        timeRecord.setEmployeeId(employeeId);
        timeRecord.setTaskId(request.getTaskId());
        timeRecord.setStartTime(request.getStartTime());
        timeRecord.setEndTime(request.getEndTime());
        timeRecord.setWorkDescription(request.getWorkDescription());

        timeRecordMapper.insert(timeRecord);

        return mapToResponse(timeRecord);
    }

    public List<TimeRecordResponse> getEmployeeTimeRecords(Long employeeId, LocalDateTime startDate, LocalDateTime endDate) {
        List<TimeRecord> records = timeRecordMapper.findByEmployeeIdAndPeriod(employeeId, startDate, endDate);
        return records.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private TimeRecordResponse mapToResponse(TimeRecord timeRecord) {
        return new TimeRecordResponse(
                timeRecord.getId(),
                timeRecord.getEmployeeId(),
                timeRecord.getTaskId(),
                timeRecord.getStartTime(),
                timeRecord.getEndTime(),
                timeRecord.getWorkDescription()
        );
    }
}
