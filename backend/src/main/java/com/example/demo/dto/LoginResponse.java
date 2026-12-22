package com.example.demo.dto;

public class LoginResponse {
    private Long user_id;
    private String username;
    private String message;
    private boolean admin;

    public LoginResponse(Long user_id, String username, String message, boolean admin) {
        this.user_id = user_id;
        this.username = username;
        this.message = message;
        this.admin = admin;
    }

    public boolean isAdmin() {
        return admin;
    }

    public Long getUser_id() {
        return user_id;
    }

    public String getUsername() {
        return username;
    }

    public String getMessage() {
        return message;
    }
}
