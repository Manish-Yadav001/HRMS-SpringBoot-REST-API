package com.Management.HRMS.dto;

import java.util.List;

public class LoginResponse {
    private String jwtToken;
    private String email;
    private String roles;

    public LoginResponse(String jwtToken, String email, String roles) {
        this.jwtToken = jwtToken;
        this.email = email;
        this.roles = roles;
    }

    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRoles() {
        return roles;
    }

    public void setRoles(String roles) {
        this.roles = roles;
    }
}
