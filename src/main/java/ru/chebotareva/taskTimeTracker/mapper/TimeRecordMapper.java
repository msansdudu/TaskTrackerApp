package ru.chebotareva.taskTimeTracker.mapper;

import org.apache.ibatis.annotations.*;
import ru.chebotareva.taskTimeTracker.model.TimeRecord;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface TimeRecordMapper {

    @Insert("INSERT INTO time_records (employee_id, task_id, start_time, end_time, work_description) " +
            "VALUES (#{employeeId}, #{taskId}, #{startTime}, #{endTime}, #{workDescription})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(TimeRecord timeRecord);

    @Select("SELECT * FROM time_records " +
            "WHERE employee_id = #{employeeId} " +
            "AND start_time >= #{startDate} " +
            "AND end_time <= #{endDate}")
    List<TimeRecord> findByEmployeeIdAndPeriod(@Param("employeeId") Long employeeId,
                                               @Param("startDate") LocalDateTime startDate,
                                               @Param("endDate") LocalDateTime endDate);
}
