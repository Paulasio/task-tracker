package uk.hmcts.tasktracker.task.api;

import uk.hmcts.tasktracker.task.Task;
import uk.hmcts.tasktracker.task.TaskStatus;

import java.time.LocalDateTime;

public record TaskResponse(
        Long id,
        String title,
        String description,
        TaskStatus status,
        LocalDateTime dueAt
) {
    public static TaskResponse from(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getDueAt()
        );
    }
}
