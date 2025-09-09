package com.loadbalancer.models;

public class File {

    private int id;
    private String fileName;
    private byte[] fileData;
    private int userId; // The ID of the user who owns this file

    public File() {}

    public File(String fileName, byte[] fileData, int userId) {
        this.fileName = fileName;
        this.fileData = fileData;
        this.userId = userId;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public byte[] getFileData() {
        return fileData;
    }

    public void setFileData(byte[] fileData) {
        this.fileData = fileData;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    @Override
    public String toString() {
        return "File{" +
                "id=" + id +
                ", fileName='" + fileName + '\'' +
                ", userId=" + userId +
                '}';
    }
}
