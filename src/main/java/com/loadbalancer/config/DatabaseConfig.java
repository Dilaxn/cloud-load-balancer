package com.loadbalancer.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Logger;

public class DatabaseConfig {

    private static final Logger LOGGER = Logger.getLogger(DatabaseConfig.class.getName());

    private static Connection mysqlConnection;
    private static Connection sqliteConnection;

    public static void initialize() {
        try {
            // Initialize MySQL connection
            LOGGER.info("Connecting to MySQL database...");
            mysqlConnection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/cloud_load_balancer",
                    "root",       // MySQL username
                    "password"    // MySQL password
            );
            LOGGER.info("MySQL database connection established.");

            // Initialize SQLite connection
            LOGGER.info("Connecting to SQLite database...");
            sqliteConnection = DriverManager.getConnection("jdbc:sqlite:cloud_load_balancer.db");
            LOGGER.info("SQLite database connection established.");
        } catch (SQLException e) {
            LOGGER.severe("Database initialization failed: " + e.getMessage());
            throw new RuntimeException("Failed to initialize databases.", e);
        }
    }

    public static Connection getMysqlConnection() {
        return mysqlConnection;
    }

    public static Connection getSqliteConnection() {
        return sqliteConnection;
    }

    public static void closeConnections() {
        try {
            if (mysqlConnection != null && !mysqlConnection.isClosed()) {
                mysqlConnection.close();
                LOGGER.info("MySQL database connection closed.");
            }
            if (sqliteConnection != null && !sqliteConnection.isClosed()) {
                sqliteConnection.close();
                LOGGER.info("SQLite database connection closed.");
            }
        } catch (SQLException e) {
            LOGGER.warning("Failed to close database connections: " + e.getMessage());
        }
    }
}
