package com.indrainc.model;

/**
 * Model class representing a website feature
 */
public class Feature {
    private String title;
    private String description;
    private String icon;
    private String actionText;
    private String actionUrl;

    public Feature() {}

    public Feature(String title, String description) {
        this.title = title;
        this.description = description;
    }

    public Feature(String title, String description, String icon, String actionText, String actionUrl) {
        this.title = title;
        this.description = description;
        this.icon = icon;
        this.actionText = actionText;
        this.actionUrl = actionUrl;
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getActionText() {
        return actionText;
    }

    public void setActionText(String actionText) {
        this.actionText = actionText;
    }

    public String getActionUrl() {
        return actionUrl;
    }

    public void setActionUrl(String actionUrl) {
        this.actionUrl = actionUrl;
    }

    @Override
    public String toString() {
        return "Feature{" +
                "title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", icon='" + icon + '\'' +
                ", actionText='" + actionText + '\'' +
                ", actionUrl='" + actionUrl + '\'' +
                '}';
    }
}

