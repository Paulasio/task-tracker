package uk.hmcts.tasktracker.task;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uk.hmcts.tasktracker.task.api.TaskRequest;

/**
 * Time complexity: O(log N) per insert (DB index), O(1) in app logic.
 * Space complexity: O(1) per request.
 */
@Service
public class TaskService {

    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public Task createTask(TaskRequest req) {
        Task task = new Task(
                req.getTitle(),
                req.getDescription(),
                req.getStatus(),
                req.getDueAt()
        );
        return repo.save(task);
    }
}
