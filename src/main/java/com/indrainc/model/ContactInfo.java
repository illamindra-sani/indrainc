package com.indrainc.model;

import java.util.List;
import java.util.ArrayList;

/**
 * Model class representing contact information
 */
public class ContactInfo {
    private String email;
    private String phone;
    private String address;
    private List<SocialLink> socialLinks;

    public ContactInfo() {
        this.socialLinks = new ArrayList<>();
    }

    public ContactInfo(String email, String phone, String address) {
        this();
        this.email = email;
        this.phone = phone;
        this.address = address;
    }

    // Getters and Setters
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<SocialLink> getSocialLinks() {
        return socialLinks;
    }

    public void setSocialLinks(List<SocialLink> socialLinks) {
        this.socialLinks = socialLinks;
    }

    public void addSocialLink(SocialLink socialLink) {
        this.socialLinks.add(socialLink);
    }

    @Override
    public String toString() {
        return "ContactInfo{" +
                "email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", address='" + address + '\'' +
                ", socialLinks=" + socialLinks.size() +
                '}';
    }
}

