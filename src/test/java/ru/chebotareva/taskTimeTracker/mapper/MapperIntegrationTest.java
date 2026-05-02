package ru.chebotareva.taskTimeTracker.mapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import ru.chebotareva.taskTimeTracker.model.Task;
import ru.chebotareva.taskTimeTracker.model.TaskStatus;
import ru.chebotareva.taskTimeTracker.model.User;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Testcontainers
class MapperIntegrationTest {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15-alpine");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
        registry.add("spring.sql.init.mode", () -> "always");
    }

    @Autowired
    private TaskMapper taskMapper;

    @Autowired
    private UserMapper userMapper;

    @Test
    void testTaskMapper() {
        Task task = new Task();
        task.setTitle("Integration Test Task");
        task.setDescription("Test Description");
        task.setStatus(TaskStatus.NEW);

        taskMapper.insert(task);
        assertNotNull(task.getId());

        Optional<Task> foundTask = taskMapper.findById(task.getId());
        assertTrue(foundTask.isPresent());
        assertEquals("Integration Test Task", foundTask.get().getTitle());

        taskMapper.updateStatus(task.getId(), TaskStatus.DONE);
        Optional<Task> updatedTask = taskMapper.findById(task.getId());
        assertEquals(TaskStatus.DONE, updatedTask.get().getStatus());
    }

    @Test
    void testUserMapper() {
        Optional<User> foundUser = userMapper.findByUsername("intern");
        assertTrue(foundUser.isPresent());
        assertEquals("intern", foundUser.get().getUsername());
    }
}
