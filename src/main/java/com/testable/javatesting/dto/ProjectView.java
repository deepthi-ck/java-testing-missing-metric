package com.testable.javatesting.dto;

public class ProjectView {

    private final Long id;
    private final String name;
    private final String status;
    private final Long ownerId;

    public ProjectView(Long id, String name, String status, Long ownerId) {
        this.id = id;
        this.name = name;
        this.status = status;
        this.ownerId = ownerId;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }

    public Long getOwnerId() {
        return ownerId;
    }
}
