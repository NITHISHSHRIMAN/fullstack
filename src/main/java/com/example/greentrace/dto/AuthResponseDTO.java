package com.example.greentrace.dto;

public class AuthResponseDTO {

    private String token;
    private String email;
    private String role;
    private Long orgId;

    public AuthResponseDTO() {
    }

    public AuthResponseDTO(String token, String email, String role, Long orgId) {
        this.token = token;
        this.email = email;
        this.role = role;
        this.orgId = orgId;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Long getOrgId() {
        return orgId;
    }

    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }
}