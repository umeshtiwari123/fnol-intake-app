package com.axa.xl.data.intake.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class AccountInformationModel {

    private String email;

    @JsonProperty("lastLogin")
    private List<LastLoginModel> lastLoginModel;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<LastLoginModel> getLastLoginModel() {
        return lastLoginModel;
    }

    public void setLastLoginModel(List<LastLoginModel> lastLoginModel) {
        this.lastLoginModel = lastLoginModel;
    }

    public AccountInformationModel() {
    }

    public AccountInformationModel(String email, List<LastLoginModel> lastLoginModel) {
        this.email = email;
        this.lastLoginModel = lastLoginModel;
    }

    @Override
    public String toString() {
        return "AccountInformationModel{" +
                "email='" + email + '\'' +
                ", lastLoginModel=" + lastLoginModel +
                '}';
    }
}
