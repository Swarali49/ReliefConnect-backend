package com.example.demo.dto;

import com.example.demo.entity.User;

public class AuthResponse {

    private String token;
    private UserResponse user;

    public static AuthResponse from(User user, String token) {
        AuthResponse response = new AuthResponse();
        response.setToken(token);
        response.setUser(UserResponse.from(user));
        return response;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public UserResponse getUser() {
        return user;
    }

    public void setUser(UserResponse user) {
        this.user = user;
    }
}
