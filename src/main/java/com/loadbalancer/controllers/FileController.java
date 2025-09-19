package com.loadbalancer.controllers;

import com.loadbalancer.models.File;
import com.loadbalancer.services.FileService;

import java.util.List;

public class FileController {

    private final FileService fileService;

    public FileController(FileService fileService) {
        this.fileService = fileService;
    }

    // Upload a file
    public String uploadFile(String fileName, byte[] fileData, int userId) {
        try {
            fileService.uploadFile(new File(fileName, fileData, userId));
            return "File uploaded successfully.";
        } catch (Exception e) {
            return "Error uploading file: " + e.getMessage();
        }
    }

    // Download a file
    public File downloadFile(int fileId) {
        try {
            return fileService.downloadFile(fileId);
        } catch (Exception e) {
            System.out.println("Error downloading file: " + e.getMessage());
            return null;
        }
    }

    // Get all files for a user
    public List<File> getFilesByUserId(int userId) {
        return fileService.getFilesByUserId(userId);
    }

    // Delete a file
    public String deleteFile(int fileId) {
        try {
            fileService.deleteFile(fileId);
            return "File deleted successfully.";
        } catch (Exception e) {
            return "Error deleting file: " + e.getMessage();
        }
    }
}
