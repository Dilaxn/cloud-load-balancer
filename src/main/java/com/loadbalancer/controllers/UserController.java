package com.loadbalancer.controllers;

import com.loadbalancer.models.User;
import com.loadbalancer.services.UserService;

import java.util.List;

public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Create a new user
    public String createUser(String username, String password, String role) {
        try {
            userService.createUser(new User(username, password, role));
            return "User created successfully.";
        } catch (Exception e) {
            return "Error creating user: " + e.getMessage();
        }
    }

    // Get a user by ID
    public User getUserById(int userId) {
        return userService.getUserById(userId);
    }

    // Get all users
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // Update user details
    public String updateUser(int userId, String username, String password, String role) {
        try {
            userService.updateUser(userId, username, password, role);
            return "User updated successfully.";
        } catch (Exception e) {
            return "Error updating user: " + e.getMessage();
        }
    }

    // Delete a user
    public String deleteUser(int userId) {
        try {
            userService.deleteUser(userId);
            return "User deleted successfully.";
        } catch (Exception e) {
            return "Error deleting user: " + e.getMessage();
        }
    }
}
