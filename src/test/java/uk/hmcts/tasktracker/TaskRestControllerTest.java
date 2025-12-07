package uk.hmcts.tasktracker;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import uk.hmcts.tasktracker.task.Task;
import uk.hmcts.tasktracker.task.TaskService;
import uk.hmcts.tasktracker.task.TaskStatus;
import uk.hmcts.tasktracker.task.api.TaskRequest;
import uk.hmcts.tasktracker.task.api.TaskRestController;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TaskRestController.class)
public class TaskRestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TaskService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void create_returnsCreatedTask() throws Exception {
        TaskRequest req = new TaskRequest();
        req.setTitle("Test");
        req.setDescription("Desc");
        req.setStatus(TaskStatus.TODO);
        req.setDueAt(LocalDateTime.now().plusDays(1));

        Task created = new Task(req.getTitle(), req.getDescription(), req.getStatus(), req.getDueAt());

        when(service.createTask(any(TaskRequest.class))).thenReturn(created);

        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Test"))
                .andExpect(jsonPath("$.status").value("TODO"));
    }
}
