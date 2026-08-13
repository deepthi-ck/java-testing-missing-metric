package com.testable.javatesting.integration;

import com.testable.javatesting.model.Project;
import com.testable.javatesting.model.Role;
import com.testable.javatesting.model.TaskItem;
import com.testable.javatesting.model.UserAccount;
import com.testable.javatesting.repository.ProjectRepository;
import com.testable.javatesting.repository.TaskItemRepository;
import com.testable.javatesting.repository.UserAccountRepository;
import com.testable.javatesting.service.ProjectService;
import com.testable.javatesting.service.TaskService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class ProjectTaskIntegrationTest {

    @Autowired
    private UserAccountRepository users;
    @Autowired
    private ProjectRepository projects;
    @Autowired
    private TaskItemRepository tasks;
    @Autowired
    private ProjectService projectService;
    @Autowired
    private TaskService taskService;
    @Autowired
    private org.springframework.security.crypto.password.PasswordEncoder encoder;

    private UserAccount manager;

    @BeforeEach
    void seed() {
        manager = new UserAccount();
        manager.setUsername("mgr-it");
        manager.setPasswordHash(encoder.encode("local-test"));
        manager.setRole(Role.MANAGER);
        manager.setActive(true);
        manager = users.save(manager);
    }

    @Test
    void createProjectAndTaskThenLoadWithJoinFetch() {
        Project project = projectService.create("mgr-it", "Atlas", "Delivery");
        TaskItem task = taskService.create("mgr-it", project.getId(), "Write API", 5, 2);
        List<TaskItem> loaded = tasks.findByProjectIdWithProject(project.getId());
        assertThat(loaded).hasSize(1);
        assertThat(loaded.get(0).getProject().getName()).isEqualTo("Atlas");
        assertThat(task.getStoryPoints()).isEqualTo(5);
        assertThat(projects.findByOwnerId(manager.getId())).hasSize(1);
        assertThat(projectService.riskForOwner(manager.getId())).isGreaterThan(0);
    }
}
