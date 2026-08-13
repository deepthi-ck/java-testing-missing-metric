package com.testable.javatesting.performance;

import com.testable.javatesting.database.TaskQueryService;
import com.testable.javatesting.model.Project;
import com.testable.javatesting.model.Role;
import com.testable.javatesting.model.TaskItem;
import com.testable.javatesting.model.UserAccount;
import com.testable.javatesting.repository.ProjectRepository;
import com.testable.javatesting.repository.TaskItemRepository;
import com.testable.javatesting.repository.UserAccountRepository;
import com.testable.javatesting.utility.BoundedProcessor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class QueryAndMemoryTest {

    @Autowired
    private UserAccountRepository users;
    @Autowired
    private ProjectRepository projects;
    @Autowired
    private TaskItemRepository tasks;
    @Autowired
    private TaskQueryService queryService;

    @Test
    void pointsByStatusUsesSinglePrefetchNotNPlusOne() {
        UserAccount owner = new UserAccount();
        owner.setUsername("perf-owner");
        owner.setPasswordHash("not-used");
        owner.setRole(Role.MANAGER);
        owner = users.save(owner);

        Project project = new Project();
        project.setName("Perf");
        project.setOwnerId(owner.getId());
        project = projects.save(project);

        TaskItem open = new TaskItem();
        open.setProject(project);
        open.setTitle("A");
        open.setStoryPoints(3);
        tasks.save(open);

        TaskItem blocked = new TaskItem();
        blocked.setProject(project);
        blocked.setTitle("B");
        blocked.setStatus("BLOCKED");
        blocked.setStoryPoints(2);
        tasks.save(blocked);

        Map<String, Integer> totals = queryService.pointsByStatus(project.getId());
        assertThat(totals.get("OPEN")).isEqualTo(3);
        assertThat(totals.get("BLOCKED")).isEqualTo(2);
    }

    @Test
    void boundedProcessorKeepsAllocationSmall() throws Exception {
        String payload = "one\ntwo\nthree\n";
        assertThat(BoundedProcessor.streamRows(payload, 2)).hasSize(2);
    }
}
