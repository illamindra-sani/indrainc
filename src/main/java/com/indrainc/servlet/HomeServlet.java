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
 * Servlet for handling home page requests
 */
@WebServlet(name = "HomeServlet", urlPatterns = {"/home", "/"})
public class HomeServlet extends HttpServlet {
    private static final Logger logger = LoggerFactory.getLogger(HomeServlet.class);
    private final WebsiteService websiteService = WebsiteService.getInstance();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        logger.info("Handling GET request for home page");
        
        try {
            // Get website information
            WebsiteInfo websiteInfo = websiteService.getWebsiteInfo();
            
            // Set attributes for JSP
            request.setAttribute("websiteInfo", websiteInfo);
            request.setAttribute("title", websiteInfo.getTitle());
            request.setAttribute("subtitle", websiteInfo.getSubtitle());
            request.setAttribute("description", websiteInfo.getDescription());
            request.setAttribute("features", websiteInfo.getFeatures());
            request.setAttribute("contactInfo", websiteInfo.getContactInfo());
            
            // Forward to JSP page
            request.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(request, response);
            
        } catch (Exception e) {
            logger.error("Error handling home page request", e);
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Internal server error");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        logger.info("Handling POST request for home page");
        
        try {
            // Handle form submissions or other POST requests
            String action = request.getParameter("action");
            
            if ("contact".equals(action)) {
                handleContactForm(request, response);
            } else {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid action");
            }
            
        } catch (Exception e) {
            logger.error("Error handling POST request", e);
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Internal server error");
        }
    }

    private void handleContactForm(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String message = request.getParameter("message");
        
        logger.info("Contact form submission: name={}, email={}", name, email);
        
        // Here you would typically save to database or send email
        // For now, just log the information
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        String jsonResponse = "{\"status\":\"success\",\"message\":\"Thank you for your message!\"}";
        response.getWriter().write(jsonResponse);
    }
}

