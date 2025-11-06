package com.axa.xl.data.intake.models;

public class LastLoginModel {

    private int id;

    private String timeStamp;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(String timeStamp) {
        this.timeStamp = timeStamp;
    }

    public LastLoginModel() {

    }

    public LastLoginModel(int id, String timeStamp) {
        this.id = id;
        this.timeStamp = timeStamp;
    }

    @Override
    public String toString() {
        return "LastLoginModel{" +
                "id=" + id +
                ", timeStamp='" + timeStamp + '\'' +
                '}';
    }
}
