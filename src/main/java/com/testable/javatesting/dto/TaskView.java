package com.testable.javatesting.dto;

public class TaskView {

    private final Long id;
    private final Long projectId;
    private final String title;
    private final String status;
    private final int storyPoints;
    private final int priority;

    public TaskView(Long id, Long projectId, String title, String status, int storyPoints, int priority) {
        this.id = id;
        this.projectId = projectId;
        this.title = title;
        this.status = status;
        this.storyPoints = storyPoints;
        this.priority = priority;
    }

    public Long getId() {
        return id;
    }

    public Long getProjectId() {
        return projectId;
    }

    public String getTitle() {
        return title;
    }

    public String getStatus() {
        return status;
    }

    public int getStoryPoints() {
        return storyPoints;
    }

    public int getPriority() {
        return priority;
    }
}
