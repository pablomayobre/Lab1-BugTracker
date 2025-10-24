package model;

public class Role {
    // Properties
    private long id;
    private String name;
    private boolean canCreateIssue;
    private boolean canEditIssue;
    private boolean canChangeStatus;
    private boolean canChangeAssignee;
    private boolean canChangeEstimate;
    private boolean canChangeFinalTime;
    private boolean canChangePriority;
    private boolean canWriteComment;
    private boolean canEditComment;
    private boolean canBeAssigned;

    // Constructor for database insertion (excludes id which is auto-generated)
    public Role(String name, boolean canCreateIssue, boolean canEditIssue, boolean canChangeStatus, 
                boolean canChangeAssignee, boolean canChangeEstimate, boolean canChangeFinalTime, 
                boolean canChangePriority, boolean canWriteComment, boolean canEditComment, boolean canBeAssigned) {
        this.name = name;
        this.canCreateIssue = canCreateIssue;
        this.canEditIssue = canEditIssue;
        this.canChangeStatus = canChangeStatus;
        this.canChangeAssignee = canChangeAssignee;
        this.canChangeEstimate = canChangeEstimate;
        this.canChangeFinalTime = canChangeFinalTime;
        this.canChangePriority = canChangePriority;
        this.canWriteComment = canWriteComment;
        this.canEditComment = canEditComment;
        this.canBeAssigned = canBeAssigned;
    }

    // Getter and Setter for id
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    // Getter and Setter for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and Setter for canCreateIssue
    public boolean getCanCreateIssue() {
        return canCreateIssue;
    }

    public void setCanCreateIssue(boolean canCreateIssue) {
        this.canCreateIssue = canCreateIssue;
    }

    // Getter and Setter for canEditIssue
    public boolean getCanEditIssue() {
        return canEditIssue;
    }

    public void setCanEditIssue(boolean canEditIssue) {
        this.canEditIssue = canEditIssue;
    }

    // Getter and Setter for canChangeStatus
    public boolean getCanChangeStatus() {
        return canChangeStatus;
    }

    public void setCanChangeStatus(boolean canChangeStatus) {
        this.canChangeStatus = canChangeStatus;
    }

    // Getter and Setter for canChangeAssignee
    public boolean getCanChangeAssignee() {
        return canChangeAssignee;
    }

    public void setCanChangeAssignee(boolean canChangeAssignee) {
        this.canChangeAssignee = canChangeAssignee;
    }

    // Getter and Setter for canChangeEstimate
    public boolean getCanChangeEstimate() {
        return canChangeEstimate;
    }

    public void setCanChangeEstimate(boolean canChangeEstimate) {
        this.canChangeEstimate = canChangeEstimate;
    }

    // Getter and Setter for canChangeFinalTime
    public boolean getCanChangeFinalTime() {
        return canChangeFinalTime;
    }

    public void setCanChangeFinalTime(boolean canChangeFinalTime) {
        this.canChangeFinalTime = canChangeFinalTime;
    }

    // Getter and Setter for canChangePriority
    public boolean getCanChangePriority() {
        return canChangePriority;
    }

    public void setCanChangePriority(boolean canChangePriority) {
        this.canChangePriority = canChangePriority;
    }

    // Getter and Setter for canWriteComment
    public boolean getCanWriteComment() {
        return canWriteComment;
    }

    public void setCanWriteComment(boolean canWriteComment) {
        this.canWriteComment = canWriteComment;
    }

    // Getter and Setter for canEditComment
    public boolean getCanEditComment() {
        return canEditComment;
    }

    public void setCanEditComment(boolean canEditComment) {
        this.canEditComment = canEditComment;
    }

    // Getter and Setter for canBeAssigned
    public boolean getCanBeAssigned() {
        return canBeAssigned;
    }

    public void setCanBeAssigned(boolean canBeAssigned) {
        this.canBeAssigned = canBeAssigned;
    }
}