package com.example.greentrace.dto;

public class RegisterDTO {

    private String orgName;
    private String email;
    private String password;
    private String role;

    public RegisterDTO() {
    }

    public RegisterDTO(String orgName, String email, String password, String role) {
        this.orgName = orgName;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public String getOrgName() {
        return orgName;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}