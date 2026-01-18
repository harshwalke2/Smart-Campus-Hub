package com.prathamesh.smartsrcoet;

import java.util.Map;

public class FeedbackModel {
    private String feedbackId;
    private String date;
    private String className;
    private String gmail;
    private String googleName;
    private String manualName;
    private Map<String, Map<String, String>> responses; // Teacher1, Teacher2, etc.
    private Map<String, Double> teacherAverages; // Teacher1: 1.0, Teacher2: 1.8, etc.

    // Empty Constructor (Needed for Firebase)
    public FeedbackModel() {
    }

    // Constructor with all fields
    public FeedbackModel(String feedbackId, String date, String className, String gmail,
                         String googleName, String manualName, Map<String, Map<String, String>> responses,
                         Map<String, Double> teacherAverages) {
        this.feedbackId = feedbackId;
        this.date = date;
        this.className = className;
        this.gmail = gmail;
        this.googleName = googleName;
        this.manualName = manualName;
        this.responses = responses;
        this.teacherAverages = teacherAverages;
    }

    // Getters & Setters
    public String getFeedbackId() {
        return feedbackId;
    }

    public void setFeedbackId(String feedbackId) {
        this.feedbackId = feedbackId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getClassName() { return className; } // Ensure this getter exists
    public void setClassName(String className) { this.className = className; }

    public String getGmail() {
        return gmail;
    }

    public void setGmail(String gmail) {
        this.gmail = gmail;
    }

    public String getGoogleName() {
        return googleName;
    }

    public void setGoogleName(String googleName) {
        this.googleName = googleName;
    }

    public String getManualName() {
        return manualName;
    }

    public void setManualName(String manualName) {
        this.manualName = manualName;
    }

    public Map<String, Map<String, String>> getResponses() {
        return responses;
    }

    public void setResponses(Map<String, Map<String, String>> responses) {
        this.responses = responses;
    }

    public Map<String, Double> getTeacherAverages() {
        return teacherAverages;
    }

    public void setTeacherAverages(Map<String, Double> teacherAverages) {
        this.teacherAverages = teacherAverages;
    }
}