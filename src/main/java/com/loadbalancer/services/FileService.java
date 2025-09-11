package com.loadbalancer.services;

import com.loadbalancer.models.File;

import java.util.ArrayList;
import java.util.List;

public class FileService {

    private final List<File> files;

    public FileService() {
        this.files = new ArrayList<>();
    }

    // Upload a file
    public void uploadFile(File file) {
        files.add(file);
    }

    // Download a file by ID
    public File downloadFile(int fileId) {
        return files.stream()
                .filter(file -> file.getId() == fileId)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("File not found"));
    }

    // Get all files for a user
    public List<File> getFilesByUserId(int userId) {
        List<File> userFiles = new ArrayList<>();
        for (File file : files) {
            if (file.getUserId() == userId) {
                userFiles.add(file);
            }
        }
        return userFiles;
    }

    // Delete a file by ID
    public void deleteFile(int fileId) {
        File file = downloadFile(fileId);
        files.remove(file);
    }
}
