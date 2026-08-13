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
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class ProjectService {

    private final ProjectRepository projects;
    private final TaskItemRepository tasks;
    private final UserAccountRepository users;
    private final AccessGuard accessGuard;
    private final TaskScoringService scoring = new TaskScoringService();

    public ProjectService(
            ProjectRepository projects,
            TaskItemRepository tasks,
            UserAccountRepository users,
            AccessGuard accessGuard) {
        this.projects = projects;
        this.tasks = tasks;
        this.users = users;
        this.accessGuard = accessGuard;
    }

    @Transactional
    public Project create(String actor, String name, String description) {
        UserAccount user = requireUser(actor);
        accessGuard.requireActive(user);
        Project project = new Project();
        project.setName(name);
        project.setDescription(description);
        project.setOwnerId(user.getId());
        Project saved = projects.save(project);
        SafeLogger.info("project_created", Map.of("projectId", saved.getId()));
        return saved;
    }

    @Transactional(readOnly = true)
    public Project get(Long id) {
        return projects.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "project not found"));
    }

    @Transactional(readOnly = true)
    public int riskForOwner(Long ownerId) {
        List<Project> owned = projects.findByOwnerId(ownerId);
        List<Long> ids = owned.stream().map(Project::getId).toList();
        if (ids.isEmpty()) {
            return 0;
        }
        List<TaskItem> loaded = tasks.findByProjectIdInWithProject(ids);
        return scoring.backlogRisk(loaded);
    }

    public Map<Long, Project> indexById(List<Project> rows) {
        return rows.stream().collect(Collectors.toMap(Project::getId, Function.identity()));
    }

    private UserAccount requireUser(String username) {
        return users.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "unknown user"));
    }
}
