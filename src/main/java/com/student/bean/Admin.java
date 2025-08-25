package com.student.bean;

/**
 * Admin.java
 * This is a model class represents an Admin entity for login purposes.
 */
public class Admin {
    private String username;
    private String password;

    // Default constructor
    public Admin() {}

    // Constructor with fields
    public Admin(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Getters and Setters
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
