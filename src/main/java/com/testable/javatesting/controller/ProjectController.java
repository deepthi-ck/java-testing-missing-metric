package com.testable.javatesting.controller;

import com.testable.javatesting.dto.CreateProjectRequest;
import com.testable.javatesting.dto.ProjectView;
import com.testable.javatesting.model.Project;
import com.testable.javatesting.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projects;

    public ProjectController(ProjectService projects) {
        this.projects = projects;
    }

    @PostMapping
    public ProjectView create(Authentication auth, @Valid @RequestBody CreateProjectRequest request) {
        Project saved = projects.create(auth.getName(), request.getName(), request.getDescription());
        return toView(saved);
    }

    @GetMapping("/{id}")
    public ProjectView get(@PathVariable Long id) {
        return toView(projects.get(id));
    }

    @GetMapping("/owner/{ownerId}/risk")
    public int risk(@PathVariable Long ownerId) {
        return projects.riskForOwner(ownerId);
    }

    private static ProjectView toView(Project project) {
        return new ProjectView(project.getId(), project.getName(), project.getStatus(), project.getOwnerId());
    }
}
