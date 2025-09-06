package com.loadbalancer.exceptions;

import java.util.logging.Level;
import java.util.logging.Logger;

public class GlobalExceptionHandler {

    private static final Logger LOGGER = Logger.getLogger(GlobalExceptionHandler.class.getName());

    // Handle CustomException
    public static String handleCustomException(CustomException exception) {
        LOGGER.log(Level.SEVERE, "CustomException occurred: " + exception.getMessage());
        return "Error (" + exception.getStatusCode() + "): " + exception.getMessage();
    }

    // Handle general exceptions
    public static String handleException(Exception exception) {
        LOGGER.log(Level.SEVERE, "An unexpected error occurred: " + exception.getMessage(), exception);
        return "An unexpected error occurred. Please try again later.";
    }
}
