package com.StudentPortal.Student.dto;

public class UserDTO {
    private String id;
    private String username;
    private String role;
    // Do not expose password or sensitive fields in DTO

    public UserDTO() {}

    public UserDTO(String id, String username, String role) {
        this.id = id;
        this.username = username;
        this.role = role;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}

