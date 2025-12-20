package com.shopglass.auth_service.dto.response;

public class ChangePasswordResponse {
    private String message;
    public String getMessage(){
        return  message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
}
