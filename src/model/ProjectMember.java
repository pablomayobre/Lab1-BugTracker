package model;

import java.time.LocalDateTime;

public class ProjectMember {
    // Properties
    private long id;
    private long userId; // References users(id)
    private long projectId; // References projects(id)
    private long roleId; // References roles(id)
    private boolean isActive;
    private LocalDateTime joinedAt;

    // Constructor for database insertion (excludes id and joinedAt which are auto-generated)
    public ProjectMember(long userId, long projectId, long roleId, boolean isActive) {
        this.userId = userId;
        this.projectId = projectId;
        this.roleId = roleId;
        this.isActive = isActive;
    }

    // Getter and Setter for id
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    // Getter and Setter for userId
    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    // Getter and Setter for projectId
    public long getProjectId() {
        return projectId;
    }

    public void setProjectId(long projectId) {
        this.projectId = projectId;
    }

    // Getter and Setter for roleId
    public long getRoleId() {
        return roleId;
    }

    public void setRoleId(long roleId) {
        this.roleId = roleId;
    }

    // Getter and Setter for isActive
    public boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

    // Getter and Setter for joinedAt
    public LocalDateTime getJoinedAt() {
        return joinedAt;
    }

    public void setJoinedAt(LocalDateTime joinedAt) {
        this.joinedAt = joinedAt;
    }
}