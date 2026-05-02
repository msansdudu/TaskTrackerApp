package ru.chebotareva.taskTimeTracker.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import ru.chebotareva.taskTimeTracker.dto.TimeRecordCreateRequest;
import ru.chebotareva.taskTimeTracker.dto.TimeRecordResponse;
import ru.chebotareva.taskTimeTracker.service.TimeRecordService;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/time-records")
@Tag(name = "Time Records", description = "Endpoints for managing time records")
@SecurityRequirement(name = "bearerAuth")
public class TimeRecordController {

    private final TimeRecordService timeRecordService;

    public TimeRecordController(TimeRecordService timeRecordService) {
        this.timeRecordService = timeRecordService;
    }

    @PostMapping
    @Operation(summary = "Create a time record for a task")
    public ResponseEntity<TimeRecordResponse> createTimeRecord(
            Authentication authentication,
            @Valid @RequestBody TimeRecordCreateRequest request) {
        String username = authentication.getName();
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(timeRecordService.createTimeRecord(username, request));
    }

    @GetMapping
    @Operation(summary = "Get time records for an employee within a period")
    public ResponseEntity<List<TimeRecordResponse>> getEmployeeTimeRecords(
            @RequestParam Long employeeId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        return ResponseEntity.ok(timeRecordService.getEmployeeTimeRecords(employeeId, startDate, endDate));
    }
}
