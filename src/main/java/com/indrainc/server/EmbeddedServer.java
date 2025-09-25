package com.indrainc.server;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.webapp.WebAppContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;

/**
 * Embedded Jetty Server for IndraInc Website
 */
public class EmbeddedServer {
    private static final Logger logger = LoggerFactory.getLogger(EmbeddedServer.class);
    private static final int PORT = 8080;
    private Server server;

    public static void main(String[] args) {
        EmbeddedServer embeddedServer = new EmbeddedServer();
        try {
            embeddedServer.start();
            logger.info("Server started successfully on port {}", PORT);
            logger.info("Open your browser and navigate to: http://localhost:{}", PORT);
            
            // Keep the server running
            embeddedServer.server.join();
        } catch (Exception e) {
            logger.error("Failed to start server", e);
            System.exit(1);
        }
    }

    public void start() throws Exception {
        server = new Server(PORT);
        
        // Create WebAppContext
        WebAppContext webAppContext = new WebAppContext();
        webAppContext.setContextPath("/");
        
        // Set the webapp directory
        String webappDir = "src/main/webapp";
        webAppContext.setResourceBase(webappDir);
        
        // Set the web.xml location
        webAppContext.setDescriptor(webappDir + "/WEB-INF/web.xml");
        
        // Add the compiled classes to the classpath
        webAppContext.setClassLoader(createClassLoader());
        
        // Configure the context
        webAppContext.setParentLoaderPriority(true);
        webAppContext.setExtractWAR(false);
        
        server.setHandler(webAppContext);
        
        // Start the server
        server.start();
        
        logger.info("IndraInc Website Server is running!");
        logger.info("Static files: http://localhost:{}/", PORT);
        logger.info("Dynamic pages: http://localhost:{}/home", PORT);
        logger.info("API endpoints: http://localhost:{}/api/info", PORT);
    }

    public void stop() throws Exception {
        if (server != null) {
            server.stop();
            logger.info("Server stopped");
        }
    }

    private ClassLoader createClassLoader() {
        try {
            // Get the target/classes directory
            String classesDir = "target/classes";
            File classesFile = new File(classesDir);
            
            if (!classesFile.exists()) {
                logger.warn("Classes directory not found: {}", classesDir);
                return Thread.currentThread().getContextClassLoader();
            }
            
            URL classesUrl = classesFile.toURI().toURL();
            return new URLClassLoader(new URL[]{classesUrl}, 
                    Thread.currentThread().getContextClassLoader());
        } catch (Exception e) {
            logger.error("Failed to create class loader", e);
            return Thread.currentThread().getContextClassLoader();
        }
    }
}





