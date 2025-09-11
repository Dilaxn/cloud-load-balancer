package com.loadbalancer.services;

import com.loadbalancer.models.User;

import java.util.ArrayList;
import java.util.List;

public class UserService {

    private final List<User> users;

    public UserService() {
        this.users = new ArrayList<>();
    }

    // Create a new user
    public void createUser(User user) {
        users.add(user);
    }

    // Get a user by ID
    public User getUserById(int userId) {
        return users.stream()
                .filter(user -> user.getId() == userId)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }

    // Get all users
    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }

    // Update user details
    public void updateUser(int userId, String username, String password, String role) {
        User user = getUserById(userId);
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(role);
    }

    // Delete a user
    public void deleteUser(int userId) {
        User user = getUserById(userId);
        users.remove(user);
    }
}
