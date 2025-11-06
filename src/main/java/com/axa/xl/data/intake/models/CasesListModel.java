package com.axa.xl.data.intake.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class CasesListModel {

    private int caseId;
    private String caseName;
    private int numberOfDocuments;
    private String status;
    private String hiddenData;
    private String createdDate;
    private String lastModifiedDate;
    private String workflowName;
    @JsonProperty("documents")
    private List<DocumentModel> documentModels;

    public int getCaseId() {
        return caseId;
    }

    public void setCaseId(int caseId) {
        this.caseId = caseId;
    }

    public String getCaseName() {
        return caseName;
    }

    public void setCaseName(String caseName) {
        this.caseName = caseName;
    }

    public int getNumberOfDocuments() {
        return numberOfDocuments;
    }

    public void setNumberOfDocuments(int numberOfDocuments) {
        this.numberOfDocuments = numberOfDocuments;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getHiddenData() {
        return hiddenData;
    }

    public void setHiddenData(String hiddenData) {
        this.hiddenData = hiddenData;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(String lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public String getWorkflowName() {
        return workflowName;
    }

    public void setWorkflowName(String workflowName) {
        this.workflowName = workflowName;
    }

    public List<DocumentModel> getDocumentModels() {
        return documentModels;
    }

    public void setDocumentModels(List<DocumentModel> documentModels) {
        this.documentModels = documentModels;
    }

    public CasesListModel() {
        // ✅ Default constructor (needed for Jackson)
    }
    public CasesListModel(int caseId, String caseName, int numberOfDocuments, String status, String hiddenData, String createdDate, String lastModifiedDate, String workflowName, List<DocumentModel> documentModels) {
        this.caseId = caseId;
        this.caseName = caseName;
        this.numberOfDocuments = numberOfDocuments;
        this.status = status;
        this.hiddenData = hiddenData;
        this.createdDate = createdDate;
        this.lastModifiedDate = lastModifiedDate;
        this.workflowName = workflowName;
        this.documentModels = documentModels;
    }

    @Override
    public String toString() {
        return "CasesListModel{" +
                "caseId=" + caseId +
                ", caseName='" + caseName + '\'' +
                ", numberOfDocuments=" + numberOfDocuments +
                ", status='" + status + '\'' +
                ", hiddenData='" + hiddenData + '\'' +
                ", createdDate='" + createdDate + '\'' +
                ", lastModifiedDate='" + lastModifiedDate + '\'' +
                ", workflowName='" + workflowName + '\'' +
                ", documentModels=" + documentModels +
                '}';
    }
}
