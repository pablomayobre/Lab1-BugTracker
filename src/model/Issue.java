package model;

import java.time.LocalDateTime;

public class Issue {
    // Properties
    private long id;
    private String title;
    private String description;
    private String status;
    private String priority;
    private String severity;
    private long reporterId;
    private long assigneeId;
    private long projectId;
    private int issueNumber;
    private int estimatedTime;
    private int executionTime;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Issue(String title, String description, String status, String priority, String severity,
                 long reporterId, long assigneeId, long projectId, int issueNumber, int estimatedTime, int executionTime) {
        this.title = title;
        this.description = description;
        this.status = status;
        this.priority = priority;
        this.severity = severity;
        this.reporterId = reporterId;
        this.assigneeId = assigneeId;
        this.projectId = projectId;
        this.issueNumber = issueNumber;
        this.estimatedTime = estimatedTime;
        this.executionTime = executionTime;
    }

    // Getter and Setter for id
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    // Getter and Setter for title
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    // Getter and Setter for description
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // Getter and Setter for status
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Getter and Setter for priority
    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    // Getter and Setter for severity
    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    // Getter and Setter for reporterId
    public long getReporterId() {
        return reporterId;
    }

    public void setReporterId(long reporterId) {
        this.reporterId = reporterId;
    }

    public long getAssigneeId() {
        return assigneeId;
    }

    public void setAssigneeId(long assigneeId) {
        this.assigneeId = assigneeId;
    }

    public long getProjectId() {
        return projectId;
    }

    public void setProjectId(long projectId) {
        this.projectId = projectId;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        this.issueNumber = issueNumber;
    }

    public int getEstimatedTime() {
        return estimatedTime;
    }

    public void setEstimatedTime(int estimatedTime) {
        this.estimatedTime = estimatedTime;
    }

    public int getExecutionTime() {
        return executionTime;
    }

    public void setExecutionTime(int executionTime) {
        this.executionTime = executionTime;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}