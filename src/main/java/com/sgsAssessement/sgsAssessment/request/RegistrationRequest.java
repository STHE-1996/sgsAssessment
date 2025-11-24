package com.sgsAssessement.sgsAssessment.request;

import lombok.Data;

@Data
public class RegistrationRequest {
    private String username;
    private String email;
    private String passwordHash;
    private String passwordHashConfirmPassword;
    private String role;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getPasswordHashConfirmPassword() {
        return passwordHashConfirmPassword;
    }

    public void setPasswordHashConfirmPassword(String passwordHashConfirmPassword) {
        this.passwordHashConfirmPassword = passwordHashConfirmPassword;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
