package com.example.clientapp.dto;

public class ConfigResponse {

    private String message;
    private String description;
    private String activeProfile;

    public ConfigResponse() {
    }

    public ConfigResponse(String message, String description, String activeProfile) {
        this.message = message;
        this.description = description;
        this.activeProfile = activeProfile;
    }

    public String getMessage() {
        return message;
    }

    public String getDescription() {
        return description;
    }

    public String getActiveProfile() {
        return activeProfile;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setActiveProfile(String activeProfile) {
        this.activeProfile = activeProfile;
    }
}