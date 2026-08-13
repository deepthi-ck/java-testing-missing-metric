package com.testable.javatesting.controller;

import com.testable.javatesting.dto.CreateTaskRequest;
import com.testable.javatesting.dto.TaskView;
import com.testable.javatesting.model.TaskItem;
import com.testable.javatesting.service.TaskService;
import com.testable.javatesting.validator.TaskRequestValidator;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/projects/{projectId}/tasks")
public class TaskController {

    private final TaskService tasks;
    private final TaskRequestValidator validator;

    public TaskController(TaskService tasks, TaskRequestValidator validator) {
        this.tasks = tasks;
        this.validator = validator;
    }

    @PostMapping
    public TaskView create(
            Authentication auth,
            @PathVariable Long projectId,
            @Valid @RequestBody CreateTaskRequest request) {
        validator.validateTitle(request.getTitle());
        validator.validatePriority(request.getPriority());
        TaskItem saved = tasks.create(
                auth.getName(),
                projectId,
                request.getTitle(),
                request.getStoryPoints(),
                request.getPriority());
        return toView(saved);
    }

    @GetMapping
    public List<TaskView> list(@PathVariable Long projectId) {
        return tasks.listForProject(projectId).stream().map(TaskController::toView).toList();
    }

    private static TaskView toView(TaskItem task) {
        return new TaskView(
                task.getId(),
                task.getProject().getId(),
                task.getTitle(),
                task.getStatus(),
                task.getStoryPoints(),
                task.getPriority());
    }
}
