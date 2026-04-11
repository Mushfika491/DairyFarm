package com.example.dairyfarm.Sinthia.QualityControlOfficer.model;

public class CorrectiveAction {
    private String actionId;
    private String issueId;
    private String description;
    private String assignedTo;
    private String status;

    public CorrectiveAction(String actionId, String issueId, String description, String assignedTo, String status) {
        this.actionId = actionId;
        this.issueId = issueId;
        this.description = description;
        this.assignedTo = assignedTo;
        this.status = status;
    }

    public String getActionId() { return actionId; }
    public void setActionId(String actionId) { this.actionId = actionId; }
    public String getIssueId() { return issueId; }
    public void setIssueId(String issueId) { this.issueId = issueId; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getAssignedTo() { return assignedTo; }
    public void setAssignedTo(String assignedTo) { this.assignedTo = assignedTo; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}