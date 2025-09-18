package com.invest_project.dto;


import jakarta.persistence.Column;
import jakarta.validation.constraints.Pattern;

public class LoginRequest {
    @Pattern(
            regexp = "^[A-Za-z0-9._%+-]+@gmail\\.com$",
            message = "Email must be a valid Gmail address (ending with @gmail.com)"
    )

    @Column(unique = true, nullable = false)
    private String email;
    @Pattern(
            regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!]).{8,}$",
            message = "Password must be at least 8 characters long and include 1 uppercase, 1 lowercase, 1 digit, and 1 special character"
    )
    private String password;

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }





}
