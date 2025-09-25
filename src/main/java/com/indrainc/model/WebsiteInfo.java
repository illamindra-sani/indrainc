package com.indrainc.model;

import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

/**
 * Model class representing website information
 */
public class WebsiteInfo {
    private String title;
    private String subtitle;
    private String description;
    private LocalDateTime lastUpdated;
    private List<Feature> features;
    private ContactInfo contactInfo;

    public WebsiteInfo() {
        this.features = new ArrayList<>();
        this.lastUpdated = LocalDateTime.now();
    }

    public WebsiteInfo(String title, String subtitle, String description) {
        this();
        this.title = title;
        this.subtitle = subtitle;
        this.description = description;
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public void setSubtitle(String subtitle) {
        this.subtitle = subtitle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(LocalDateTime lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public List<Feature> getFeatures() {
        return features;
    }

    public void setFeatures(List<Feature> features) {
        this.features = features;
    }

    public ContactInfo getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(ContactInfo contactInfo) {
        this.contactInfo = contactInfo;
    }

    public void addFeature(Feature feature) {
        this.features.add(feature);
    }

    @Override
    public String toString() {
        return "WebsiteInfo{" +
                "title='" + title + '\'' +
                ", subtitle='" + subtitle + '\'' +
                ", description='" + description + '\'' +
                ", lastUpdated=" + lastUpdated +
                ", features=" + features.size() +
                '}';
    }
}

