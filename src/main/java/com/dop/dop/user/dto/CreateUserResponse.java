package com.dop.dop.user.dto;

public class CreateUserResponse {
    private String accessToken;

    private UserResponse user;

    public CreateUserResponse(String accessToken, UserResponse user) {
        this.accessToken = accessToken;
        this.user = user;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public UserResponse getUser() {
        return user;
    }
}