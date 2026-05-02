package ru.chebotareva.taskTimeTracker.mapper;

import org.apache.ibatis.annotations.*;
import ru.chebotareva.taskTimeTracker.model.Task;
import ru.chebotareva.taskTimeTracker.model.TaskStatus;

import java.util.Optional;

@Mapper
public interface TaskMapper {

    @Insert("INSERT INTO tasks (title, description, status) VALUES (#{title}, #{description}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Task task);

    @Select("SELECT * FROM tasks WHERE id = #{id}")
    Optional<Task> findById(Long id);

    @Update("UPDATE tasks SET status = #{status} WHERE id = #{id}")
    void updateStatus(@Param("id") Long id, @Param("status") TaskStatus status);
}
