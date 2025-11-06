package com.axa.xl.data.intake.models;

public class TasksToDoModel {

    private String workflowId;
    private String workflowName;
    private int totalCases;
    private int casesToReview;
    private String createdDate;
    private String lastUpdatedDate;

    public TasksToDoModel(String workflowId, String workflowName, int totalCases, int casesToReview, String createdDate, String lastUpdatedDate) {
        this.workflowId = workflowId;
        this.workflowName = workflowName;
        this.totalCases = totalCases;
        this.casesToReview = casesToReview;
        this.createdDate = createdDate;
        this.lastUpdatedDate = lastUpdatedDate;
    }

    public TasksToDoModel() {
        // Required by Jackson
    }

    public String getWorkflowId() {
        return workflowId;
    }

    public void setWorkflowId(String workflowId) {
        this.workflowId = workflowId;
    }

    public String getWorkflowName() {
        return workflowName;
    }

    public void setWorkflowName(String workflowName) {
        this.workflowName = workflowName;
    }

    public int getTotalCases() {
        return totalCases;
    }

    public void setTotalCases(int totalCases) {
        this.totalCases = totalCases;
    }

    public int getCasesToReview() {
        return casesToReview;
    }

    public void setCasesToReview(int casesToReview) {
        this.casesToReview = casesToReview;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastUpdatedDate() {
        return lastUpdatedDate;
    }

    public void setLastUpdatedDate(String lastUpdatedDate) {
        this.lastUpdatedDate = lastUpdatedDate;
    }
}
