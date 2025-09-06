package com.loadbalancer.config;

import java.util.logging.Logger;

public class AppConfig {

    private static final Logger LOGGER = Logger.getLogger(AppConfig.class.getName());

    public static void initialize() {
        try {
            // Load application properties
            LOGGER.info("Loading application configurations...");
            loadProperties();

            // Initialize database connections
            LOGGER.info("Initializing database connections...");
            DatabaseConfig.initialize();

            LOGGER.info("Application configurations initialized successfully.");
        } catch (Exception e) {
            LOGGER.severe("Failed to initialize application configurations: " + e.getMessage());
            throw new RuntimeException("Application initialization failed.", e);
        }
    }

    private static void loadProperties() {
        // Logic to load application properties from application.properties
        // Example: Properties props = new Properties();
        // props.load(AppConfig.class.getResourceAsStream("/application.properties"));
    }
}
