package com.prathamesh.smartsrcoes;

public class ResQModel {

    private String name;
    private String description;
    private String date;
    private String time;
    private String uid;
    private String location;
    private String imgURL;
    private String subject;
    private String status;

    // Empty Constructor (Needed for Firebase)
    public ResQModel() {
    }

    // Constructor with all fields
    public ResQModel(String name, String description, String date, String time, String uid,
                     String location, String imgURL, String subject, String status) {
        this.name = name;
        this.description = description;
        this.date = date;
        this.time = time;
        this.uid = uid;
        this.location = location;
        this.imgURL = imgURL;
        this.subject = subject;
        this.status = status;
    }

    // Getters & Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getImgURL() {
        return imgURL;
    }

    public void setImgURL(String imgURL) {
        this.imgURL = imgURL;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
