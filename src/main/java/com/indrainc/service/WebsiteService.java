package com.indrainc.service;

import com.indrainc.model.WebsiteInfo;
import com.indrainc.model.Feature;
import com.indrainc.model.ContactInfo;
import com.indrainc.model.SocialLink;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;

/**
 * Service class for managing website data
 */
public class WebsiteService {
    private static final Logger logger = LoggerFactory.getLogger(WebsiteService.class);
    
    private static WebsiteService instance;
    private WebsiteInfo websiteInfo;

    private WebsiteService() {
        initializeWebsiteData();
    }

    public static synchronized WebsiteService getInstance() {
        if (instance == null) {
            instance = new WebsiteService();
        }
        return instance;
    }

    private void initializeWebsiteData() {
        logger.info("Initializing website data...");
        
        websiteInfo = new WebsiteInfo(
            "Welcome to IndraInc",
            "A modern, responsive Java web application",
            "This is a beautiful, responsive website built with Java, featuring modern design, smooth animations, and clean architecture."
        );

        // Add features
        websiteInfo.addFeature(new Feature(
            "About",
            "This is a modern Java web application with responsive design, beautiful gradients, and smooth animations.",
            "fas fa-info-circle",
            "Learn More",
            "#about"
        ));

        websiteInfo.addFeature(new Feature(
            "Features",
            "• Responsive design that works on all devices\n" +
            "• Modern Java backend with servlets\n" +
            "• Clean, semantic HTML structure\n" +
            "• Glassmorphism design elements",
            "fas fa-star",
            "View Features",
            "#features"
        ));

        websiteInfo.addFeature(new Feature(
            "Contact",
            "Get in touch with us for any questions or inquiries. We'd love to hear from you!",
            "fas fa-envelope",
            "Contact Us",
            "#contact"
        ));

        // Set contact information
        ContactInfo contactInfo = new ContactInfo(
            "contact@indrainc.com",
            "+1 (555) 123-4567",
            "123 Business St, City, State 12345"
        );

        // Add social links
        contactInfo.addSocialLink(new SocialLink("Twitter", "https://twitter.com/indrainc", "fab fa-twitter"));
        contactInfo.addSocialLink(new SocialLink("LinkedIn", "https://linkedin.com/company/indrainc", "fab fa-linkedin"));
        contactInfo.addSocialLink(new SocialLink("GitHub", "https://github.com/indrainc", "fab fa-github"));

        websiteInfo.setContactInfo(contactInfo);
        
        logger.info("Website data initialized successfully");
    }

    public WebsiteInfo getWebsiteInfo() {
        return websiteInfo;
    }

    public void updateWebsiteInfo(WebsiteInfo newInfo) {
        this.websiteInfo = newInfo;
        logger.info("Website information updated");
    }

    public String getWebsiteTitle() {
        return websiteInfo.getTitle();
    }

    public String getWebsiteSubtitle() {
        return websiteInfo.getSubtitle();
    }

    public String getWebsiteDescription() {
        return websiteInfo.getDescription();
    }
}

