package com.axa.xl.data.intake.models;

import org.springframework.context.annotation.Configuration;

@Configuration
public class DataIntakeUserModel {


    private String workFlowName;

    private String workFlowDescription;

    public String getWorkFlowName() {
        return workFlowName;
    }

    public void setWorkFlowName(String workFlowName) {
        this.workFlowName = workFlowName;
    }

    public String getWorkFlowDescription() {
        return workFlowDescription;
    }

    public void setWorkFlowDescription(String workFlowDescription) {
        this.workFlowDescription = workFlowDescription;
    }
}
