package com.example.authorizationservice;

import jakarta.validation.constraints.NotBlank;

public class User {

    @NotBlank(message = "User name is required")
    private String user;

    @NotBlank(message = "Password is required")
    private String password;

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}