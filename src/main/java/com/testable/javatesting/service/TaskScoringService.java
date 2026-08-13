package com.testable.javatesting.service;

import com.testable.javatesting.model.TaskItem;

import java.util.List;

/**
 * Linear (O(n)) scoring. One loop, no nested collection scans, CC well under 15.
 */
public class TaskScoringService {

    public int backlogRisk(List<TaskItem> tasks) {
        if (tasks == null || tasks.isEmpty()) {
            return 0;
        }
        int openPoints = 0;
        int blocked = 0;
        int highPriority = 0;
        for (TaskItem task : tasks) {
            if ("OPEN".equals(task.getStatus()) || "IN_PROGRESS".equals(task.getStatus())) {
                openPoints += task.getStoryPoints();
            }
            if ("BLOCKED".equals(task.getStatus())) {
                blocked += 1;
            }
            if (task.getPriority() <= 2) {
                highPriority += 1;
            }
        }
        int risk = openPoints + blocked * 5 + highPriority * 2;
        if (risk > 100) {
            return 100;
        }
        return Math.max(risk, 0);
    }

    public String slaBand(int risk, boolean criticalProject, boolean executiveSponsor) {
        if (risk >= 80 && criticalProject) {
            return "P1";
        }
        if (risk >= 50 || executiveSponsor) {
            return "P2";
        }
        if (risk >= 20) {
            return "P3";
        }
        return "P4";
    }
}
