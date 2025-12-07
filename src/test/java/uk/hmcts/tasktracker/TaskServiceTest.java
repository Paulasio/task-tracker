package uk.hmcts.tasktracker;

import org.junit.jupiter.api.Test;
import uk.hmcts.tasktracker.task.*;
import uk.hmcts.tasktracker.task.api.TaskRequest;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

public class TaskServiceTest {

    @Test
    void createsTaskCorrectly() {
        TaskRepository repo = mock(TaskRepository.class);
        TaskService service = new TaskService(repo);

        TaskRequest req = new TaskRequest();
        req.setTitle("Test");
        req.setDescription("Desc");
        req.setStatus(TaskStatus.TODO);
        req.setDueAt(LocalDateTime.now().plusDays(1));

        Task saved = new Task(req.getTitle(), req.getDescription(), req.getStatus(), req.getDueAt());
        when(repo.save(any(Task.class))).thenReturn(saved);

        Task result = service.createTask(req);
        assertThat(result.getTitle()).isEqualTo("Test");
    }
}
