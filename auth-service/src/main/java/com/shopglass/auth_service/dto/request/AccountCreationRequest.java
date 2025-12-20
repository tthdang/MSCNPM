package com.shopglass.auth_service.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

public class AccountCreationRequest {
    @NotBlank(message = "Username không được để trống")
    private String username;

    @NotBlank(message = "Password không được để trống")
    private String password;

    @NotBlank(message = "Tên khách hàng không được để trống")
    private String fullName;  // Tên khách hàng

    // Các field khác để trống (người dùng bổ sung sau)
    private String phone;
    private String email;
    private String address;

    // Getter/Setter chuẩn
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
