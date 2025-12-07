package uk.hmcts.tasktracker.task.web;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import uk.hmcts.tasktracker.task.Task;
import uk.hmcts.tasktracker.task.TaskService;
import uk.hmcts.tasktracker.task.TaskStatus;
import uk.hmcts.tasktracker.task.api.TaskRequest;

@Controller
@RequestMapping("/tasks")
public class TaskViewController {

    private final TaskService service;

    public TaskViewController(TaskService service) {
        this.service = service;
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("taskForm", new TaskForm());
        model.addAttribute("statuses", TaskStatus.values());
        return "tasks/new";
    }

    @PostMapping
    public String createTask(
            @Valid @ModelAttribute("taskForm") TaskForm form,
            BindingResult errors,
            Model model) {

        if (errors.hasErrors()) {
            model.addAttribute("statuses", TaskStatus.values());
            return "tasks/new";
        }

        TaskRequest req = new TaskRequest();
        req.setTitle(form.getTitle());
        req.setDescription(form.getDescription());
        req.setStatus(form.getStatus());
        req.setDueAt(form.getDueAt());

        Task created = service.createTask(req);
        model.addAttribute("task", created);
        return "tasks/success";
    }
}
