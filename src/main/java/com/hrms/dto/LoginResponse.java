package com.hrms.dto;

public class LoginResponse {

	private String message;
    private String role;
    private Long id;
    private String name;

    public LoginResponse(
            String message,
            String role,
            Long id,
            String name) {

        this.message = message;
        this.role = role;
        this.id = id;
        this.name = name;
    }

    public String getMessage() {
        return message;
    }

    public String getRole() {
        return role;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
