package com.loadbalancer;

import com.loadbalancer.config.*;
import com.loadbalancer.services.LoadBalancerService;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.logging.Logger;

public class Main extends Application {

    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());
    private static LoadBalancerService loadBalancerService;

    @Override
    public void start(Stage primaryStage) {
        try {
            // Initialize the application configuration
            AppConfig.initialize();

            // Load the main dashboard GUI
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/templates/login.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            primaryStage.setScene(scene);
            primaryStage.setTitle("Cloud Load Balancer - Login");
            primaryStage.show();

            LOGGER.info("Application started successfully.");
        } catch (Exception e) {
            LOGGER.severe("Failed to start the application: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        LOGGER.info("Starting Cloud Load Balancer application...");

        // Initialize services
        loadBalancerService = new LoadBalancerService();

        // Start the JavaFX application
        launch(args);
    }
}
