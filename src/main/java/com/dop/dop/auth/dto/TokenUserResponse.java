package com.dop.dop.auth.dto;

import java.util.Date;

public class TokenUserResponse {
    private Long id;
    private String email;
    private String name;
    private Date issuedAt;
    private Date expiresAt;

    public TokenUserResponse(Long id, String email, String name, Date issuedAt, Date expiresAt) {
        this.id = id;
        this.email = email;
        this.name = name;
        this.issuedAt = issuedAt;
        this.expiresAt = expiresAt;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public Date getIssuedAt() {
        return issuedAt;
    }

    public Date getExpiresAt() {
        return expiresAt;
    }
}