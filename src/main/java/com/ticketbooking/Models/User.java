package com.ticketbooking.Models;

import java.time.LocalDateTime;

public class User {
    private int userId;
    private String userName;
    private String role;
    private int activeYn;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String password;

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public int getActiveYn() {
        return activeYn;
    }

    public void setActiveYn(int activeYn) {
        this.activeYn = activeYn;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", userName='" + userName + '\'' +
                ", role='" + role + '\'' +
                ", activeYn=" + activeYn +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }





}
