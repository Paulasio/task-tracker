package uk.hmcts.tasktracker.task.api;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uk.hmcts.tasktracker.task.Task;
import uk.hmcts.tasktracker.task.TaskService;

@RestController
@RequestMapping("/api/tasks")
public class TaskRestController {

    private final TaskService service;

    public TaskRestController(TaskService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<TaskResponse> create(@Valid @RequestBody TaskRequest req) {
        Task created = service.createTask(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(TaskResponse.from(created));
    }
}
