package com.shopglass.auth_service.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.shopglass.auth_service.entity.Role;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class LoginResponse {
    private String message;
    private Role role;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
