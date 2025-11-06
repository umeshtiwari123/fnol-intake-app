package com.axa.xl.data.intake.models;

public class DocumentModel {

    private int documentId;

    private String documentLabelName;

    public int getDocumentId() {
        return documentId;
    }

    public void setDocumentId(int documentId) {
        this.documentId = documentId;
    }

    public String getDocumentLabelName() {
        return documentLabelName;
    }

    public void setDocumentLabelName(String documentLabelName) {
        this.documentLabelName = documentLabelName;
    }

    public DocumentModel(int documentId, String documentLabelName) {
        this.documentId = documentId;
        this.documentLabelName = documentLabelName;
    }

    public DocumentModel(){
        // No Argument Constructor for Jackson
    }

    @Override
    public String toString() {
        return "DocumentModel{" +
                "documentId=" + documentId +
                ", documentLabelName='" + documentLabelName + '\'' +
                '}';
    }
}
