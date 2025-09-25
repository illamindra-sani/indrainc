package com.indrainc.servlet;

import com.indrainc.model.WebsiteInfo;
import com.indrainc.service.WebsiteService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet for handling API requests
 */
@WebServlet(name = "ApiServlet", urlPatterns = {"/api/*"})
public class ApiServlet extends HttpServlet {
    private static final Logger logger = LoggerFactory.getLogger(ApiServlet.class);
    private final WebsiteService websiteService = WebsiteService.getInstance();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        logger.info("API GET request: {}", pathInfo);
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        try {
            if (pathInfo == null || pathInfo.equals("/") || pathInfo.equals("/info")) {
                // Return website information
                WebsiteInfo websiteInfo = websiteService.getWebsiteInfo();
                String json = objectMapper.writeValueAsString(websiteInfo);
                response.getWriter().write(json);
                
            } else if (pathInfo.equals("/features")) {
                // Return features only
                String json = objectMapper.writeValueAsString(websiteService.getWebsiteInfo().getFeatures());
                response.getWriter().write(json);
                
            } else if (pathInfo.equals("/contact")) {
                // Return contact information
                String json = objectMapper.writeValueAsString(websiteService.getWebsiteInfo().getContactInfo());
                response.getWriter().write(json);
                
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                response.getWriter().write("{\"error\":\"Endpoint not found\"}");
            }
            
        } catch (Exception e) {
            logger.error("Error handling API request", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\":\"Internal server error\"}");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        logger.info("API POST request: {}", pathInfo);
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        try {
            if (pathInfo.equals("/contact")) {
                handleContactSubmission(request, response);
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                response.getWriter().write("{\"error\":\"Endpoint not found\"}");
            }
            
        } catch (Exception e) {
            logger.error("Error handling API POST request", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\":\"Internal server error\"}");
        }
    }

    private void handleContactSubmission(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        // Parse JSON request body
        StringBuilder jsonBuffer = new StringBuilder();
        String line;
        while ((line = request.getReader().readLine()) != null) {
            jsonBuffer.append(line);
        }
        
        String jsonRequest = jsonBuffer.toString();
        logger.info("Contact submission: {}", jsonRequest);
        
        // Here you would parse the JSON and process the contact form
        // For now, just return a success response
        
        String jsonResponse = "{\"status\":\"success\",\"message\":\"Thank you for your message!\"}";
        response.getWriter().write(jsonResponse);
    }
}

