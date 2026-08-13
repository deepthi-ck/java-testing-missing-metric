package com.testable.javatesting.service;

import com.testable.javatesting.model.Project;
import com.testable.javatesting.model.TaskItem;
import com.testable.javatesting.model.UserAccount;
import com.testable.javatesting.repository.ProjectRepository;
import com.testable.javatesting.repository.TaskItemRepository;
import com.testable.javatesting.repository.UserAccountRepository;
import com.testable.javatesting.security.AccessGuard;
import com.testable.javatesting.utility.SafeLogger;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@Service
public class TaskService {

    private final TaskItemRepository tasks;
    private final ProjectRepository projects;
    private final UserAccountRepository users;
    private final AccessGuard accessGuard;
    private final NotificationService notifications;

    public TaskService(
            TaskItemRepository tasks,
            ProjectRepository projects,
            UserAccountRepository users,
            AccessGuard accessGuard,
            NotificationService notifications) {
        this.tasks = tasks;
        this.projects = projects;
        this.users = users;
        this.accessGuard = accessGuard;
        this.notifications = notifications;
    }

    @Transactional
    public TaskItem create(String actor, Long projectId, String title, int points, int priority) {
        UserAccount user = users.findByUsername(actor)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "unknown user"));
        Project project = projects.findById(projectId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "project not found"));
        accessGuard.assertCanManageProject(user, project.getOwnerId());
        if (points < 1 || points > 21) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "story points out of range");
        }
        TaskItem task = new TaskItem();
        task.setProject(project);
        task.setTitle(title);
        task.setStoryPoints(points);
        task.setPriority(priority);
        TaskItem saved = tasks.save(task);
        notifications.submit("task-created:" + saved.getId());
        SafeLogger.info("task_created", Map.of("taskId", saved.getId(), "projectId", projectId));
        return saved;
    }

    @Transactional(readOnly = true)
    public List<TaskItem> listForProject(Long projectId) {
        return tasks.findByProjectIdWithProject(projectId);
    }
}
