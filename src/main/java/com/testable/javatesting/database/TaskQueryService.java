package com.testable.javatesting.database;

import com.testable.javatesting.model.TaskItem;
import com.testable.javatesting.repository.TaskItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Database Query Analysis: load related rows in one JOIN FETCH / IN query, then loop in memory.
 * Never issues a repository call inside the loop (avoids N+1).
 */
@Service
public class TaskQueryService {

    private final TaskItemRepository tasks;

    public TaskQueryService(TaskItemRepository tasks) {
        this.tasks = tasks;
    }

    @Transactional(readOnly = true)
    public Map<String, Integer> pointsByStatus(Long projectId) {
        List<TaskItem> loaded = tasks.findByProjectIdWithProject(projectId);
        Map<String, Integer> totals = new HashMap<>();
        for (TaskItem task : loaded) {
            totals.merge(task.getStatus(), task.getStoryPoints(), Integer::sum);
        }
        return totals;
    }
}
