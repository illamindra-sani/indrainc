package com.indrainc.server;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

/**
 * Simple HTTP Server for serving static files and basic servlet functionality
 */
public class SimpleHttpServer {
    private static final Logger logger = LoggerFactory.getLogger(SimpleHttpServer.class);
    private static final int PORT = 8080;
    private HttpServer server;

    public static void main(String[] args) {
        SimpleHttpServer httpServer = new SimpleHttpServer();
        try {
            httpServer.start();
            logger.info("Simple HTTP Server started on port {}", PORT);
            logger.info("Open your browser and navigate to: http://localhost:{}", PORT);
            
            // Keep the server running
            Thread.currentThread().join();
        } catch (Exception e) {
            logger.error("Failed to start server", e);
            System.exit(1);
        }
    }

    public void start() throws Exception {
        server = HttpServer.create(new InetSocketAddress(PORT), 0);
        
        // Static file handler
        server.createContext("/", new StaticFileHandler());
        
        // API handlers
        server.createContext("/api/info", new ApiInfoHandler());
        server.createContext("/api/features", new ApiFeaturesHandler());
        server.createContext("/api/contact", new ApiContactHandler());
        
        // Dynamic page handler
        server.createContext("/home", new HomePageHandler());
        
        server.setExecutor(null);
        server.start();
        
        logger.info("IndraInc Simple HTTP Server is running!");
        logger.info("Static files: http://localhost:{}/", PORT);
        logger.info("Dynamic pages: http://localhost:{}/home", PORT);
        logger.info("API endpoints: http://localhost:{}/api/info", PORT);
    }

    public void stop() {
        if (server != null) {
            server.stop(0);
            logger.info("Server stopped");
        }
    }

    // Static file handler
    static class StaticFileHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            if (path.equals("/")) {
                path = "/index.html";
            }
            
            String filePath = "src/main/webapp" + path;
            File file = new File(filePath);
            
            if (file.exists() && file.isFile()) {
                // Set content type
                String contentType = getContentType(path);
                exchange.getResponseHeaders().set("Content-Type", contentType);
                
                // Send file
                exchange.sendResponseHeaders(200, file.length());
                try (FileInputStream fis = new FileInputStream(file);
                     OutputStream os = exchange.getResponseBody()) {
                    byte[] buffer = new byte[1024];
                    int bytesRead;
                    while ((bytesRead = fis.read(buffer)) != -1) {
                        os.write(buffer, 0, bytesRead);
                    }
                }
            } else {
                // 404 Not Found
                String response = "<h1>404 - Page Not Found</h1><p>The requested page was not found.</p>";
                exchange.getResponseHeaders().set("Content-Type", "text/html");
                exchange.sendResponseHeaders(404, response.length());
                try (OutputStream os = exchange.getResponseBody()) {
                    os.write(response.getBytes());
                }
            }
        }
        
        private String getContentType(String path) {
            if (path.endsWith(".html")) return "text/html";
            if (path.endsWith(".css")) return "text/css";
            if (path.endsWith(".js")) return "application/javascript";
            if (path.endsWith(".json")) return "application/json";
            if (path.endsWith(".png")) return "image/png";
            if (path.endsWith(".jpg") || path.endsWith(".jpeg")) return "image/jpeg";
            return "text/plain";
        }
    }

    // API Info handler
    static class ApiInfoHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String response = "{\n" +
                    "  \"title\": \"SpiceGarden\",\n" +
                    "  \"subtitle\": \"Authentic Indian Rice, Millets & Spices\",\n" +
                    "  \"description\": \"Discover the rich heritage of Indian grains and aromatic spices, handpicked from the finest farms across India. We bring you authentic products that preserve traditional agricultural practices.\",\n" +
                    "  \"lastUpdated\": \"2024-09-12T14:00:00Z\",\n" +
                    "  \"version\": \"1.0.0\",\n" +
                    "  \"cuisine\": \"Indian Traditional\",\n" +
                    "  \"rating\": 4.9,\n" +
                    "  \"deliveryTime\": \"2-3 days\",\n" +
                    "  \"organic\": true,\n" +
                    "  \"farmDirect\": true\n" +
                    "}";
            
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            exchange.sendResponseHeaders(200, response.length());
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response.getBytes());
            }
        }
    }

    // API Features handler
    static class ApiFeaturesHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String response = "[\n" +
                    "  {\n" +
                    "    \"title\": \"Our Products\",\n" +
                    "    \"description\": \"Discover our premium collection of authentic Indian rice varieties, nutritious millets, and aromatic spice powders sourced directly from traditional farms across India.\",\n" +
                    "    \"icon\": \"fas fa-seedling\",\n" +
                    "    \"actionText\": \"View All Products\",\n" +
                    "    \"actionUrl\": \"#products\",\n" +
                    "    \"products\": [\"Basmati Rice\", \"Brown Rice\", \"Foxtail Millet\", \"Garam Masala\", \"Turmeric Powder\", \"Cumin Seeds\"]\n" +
                    "  },\n" +
                    "  {\n" +
                    "    \"title\": \"Why Choose Us\",\n" +
                    "    \"description\": \"• 100% organic and chemical-free products\\n• Direct sourcing from traditional Indian farmers\\n• Premium quality rice and millets\\n• Authentic spice blends with traditional recipes\",\n" +
                    "    \"icon\": \"fas fa-star\",\n" +
                    "    \"actionText\": \"Learn More\",\n" +
                    "    \"actionUrl\": \"#about\"\n" +
                    "  },\n" +
                    "  {\n" +
                    "    \"title\": \"Delivery & Shipping\",\n" +
                    "    \"description\": \"Get authentic Indian rice, millets, and spices delivered fresh to your doorstep. We ensure proper packaging and fast delivery to maintain the quality and aroma of our products.\",\n" +
                    "    \"icon\": \"fas fa-truck\",\n" +
                    "    \"actionText\": \"Order Now\",\n" +
                    "    \"actionUrl\": \"#order\",\n" +
                    "    \"deliveryTime\": \"2-3 days\",\n" +
                    "    \"freeDelivery\": \"Over ₹500\"\n" +
                    "  }\n" +
                    "]";
            
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            exchange.sendResponseHeaders(200, response.length());
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response.getBytes());
            }
        }
    }

    // API Contact handler
    static class ApiContactHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String response = "{\n" +
                    "  \"email\": \"hello@spicegarden.in\",\n" +
                    "  \"phone\": \"+91 98765 43210\",\n" +
                    "  \"address\": \"123 Spice Market, Delhi, India 110001\",\n" +
                    "  \"hours\": \"Mon-Sun: 9:00 AM - 8:00 PM\",\n" +
                    "  \"deliveryTime\": \"2-3 days\",\n" +
                    "  \"freeDelivery\": \"Orders over ₹500\",\n" +
                    "  \"socialLinks\": [\n" +
                    "    {\n" +
                    "      \"platform\": \"Facebook\",\n" +
                    "      \"url\": \"https://facebook.com/spicegarden\",\n" +
                    "      \"icon\": \"fab fa-facebook\"\n" +
                    "    },\n" +
                    "    {\n" +
                    "      \"platform\": \"Instagram\",\n" +
                    "      \"url\": \"https://instagram.com/spicegarden\",\n" +
                    "      \"icon\": \"fab fa-instagram\"\n" +
                    "    },\n" +
                    "    {\n" +
                    "      \"platform\": \"Twitter\",\n" +
                    "      \"url\": \"https://twitter.com/spicegarden\",\n" +
                    "      \"icon\": \"fab fa-twitter\"\n" +
                    "    },\n" +
                    "    {\n" +
                    "      \"platform\": \"YouTube\",\n" +
                    "      \"url\": \"https://youtube.com/spicegarden\",\n" +
                    "      \"icon\": \"fab fa-youtube\"\n" +
                    "    }\n" +
                    "  ]\n" +
                    "}";
            
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            exchange.sendResponseHeaders(200, response.length());
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response.getBytes());
            }
        }
    }

    // Home page handler
    static class HomePageHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String html = "<!DOCTYPE html>\n" +
                    "<html lang=\"en\">\n" +
                    "<head>\n" +
                    "    <meta charset=\"UTF-8\">\n" +
                    "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
                    "    <title>IndraInc - Java Web Application</title>\n" +
                    "    <link rel=\"stylesheet\" href=\"/css/main.css\">\n" +
                    "    <link rel=\"stylesheet\" href=\"/css/responsive.css\">\n" +
                    "    <link rel=\"stylesheet\" href=\"https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css\">\n" +
                    "</head>\n" +
                    "<body>\n" +
                    "    <div class=\"container\">\n" +
                    "        <header>\n" +
                    "            <h1>Welcome to IndraInc</h1>\n" +
                    "            <p class=\"subtitle\">A modern, responsive Java web application</p>\n" +
                    "        </header>\n" +
                    "        <main>\n" +
                    "            <div class=\"card\">\n" +
                    "                <h2><i class=\"fas fa-info-circle\"></i> About</h2>\n" +
                    "                <p>This is a modern Java web application with responsive design, beautiful gradients, and smooth animations. Built with Jakarta EE and Maven.</p>\n" +
                    "                <a href=\"/\" class=\"btn\">Learn More</a>\n" +
                    "            </div>\n" +
                    "            <div class=\"card\">\n" +
                    "                <h2><i class=\"fas fa-star\"></i> Features</h2>\n" +
                    "                <p>• Responsive design that works on all devices<br>\n" +
                    "                • Modern Java backend with servlets<br>\n" +
                    "                • Clean, semantic HTML structure<br>\n" +
                    "                • Glassmorphism design elements</p>\n" +
                    "                <a href=\"/api/features\" class=\"btn\">View Features</a>\n" +
                    "            </div>\n" +
                    "            <div class=\"card\">\n" +
                    "                <h2><i class=\"fas fa-envelope\"></i> Contact</h2>\n" +
                    "                <p>Get in touch with us for any questions or inquiries. We'd love to hear from you!</p>\n" +
                    "                <a href=\"/api/contact\" class=\"btn\">Contact Us</a>\n" +
                    "            </div>\n" +
                    "        </main>\n" +
                    "        <footer>\n" +
                    "            <p>&copy; 2024 IndraInc. All rights reserved.</p>\n" +
                    "            <div class=\"social-links\">\n" +
                    "                <a href=\"https://twitter.com/indrainc\"><i class=\"fab fa-twitter\"></i> Twitter</a>\n" +
                    "                <a href=\"https://linkedin.com/company/indrainc\"><i class=\"fab fa-linkedin\"></i> LinkedIn</a>\n" +
                    "                <a href=\"https://github.com/indrainc\"><i class=\"fab fa-github\"></i> GitHub</a>\n" +
                    "            </div>\n" +
                    "        </footer>\n" +
                    "    </div>\n" +
                    "    <script src=\"/js/utils.js\"></script>\n" +
                    "    <script src=\"/js/main.js\"></script>\n" +
                    "</body>\n" +
                    "</html>";
            
            exchange.getResponseHeaders().set("Content-Type", "text/html");
            exchange.sendResponseHeaders(200, html.length());
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(html.getBytes());
            }
        }
    }
}
