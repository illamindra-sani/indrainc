package com.indrainc.model;

/**
 * Model class representing a social media link
 */
public class SocialLink {
    private String platform;
    private String url;
    private String icon;

    public SocialLink() {}

    public SocialLink(String platform, String url) {
        this.platform = platform;
        this.url = url;
    }

    public SocialLink(String platform, String url, String icon) {
        this.platform = platform;
        this.url = url;
        this.icon = icon;
    }

    // Getters and Setters
    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    @Override
    public String toString() {
        return "SocialLink{" +
                "platform='" + platform + '\'' +
                ", url='" + url + '\'' +
                ", icon='" + icon + '\'' +
                '}';
    }
}

