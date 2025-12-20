package com.shopglass.auth_service.api;

import com.shopglass.auth_service.dto.request.AccountCreationRequest;
import com.shopglass.auth_service.dto.request.LoginRequest;
import com.shopglass.auth_service.dto.response.LoginResponse;
import com.shopglass.auth_service.entity.User;
import com.shopglass.auth_service.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request){
        LoginResponse response = authService.login(request.getUsername(), request.getPassword());
        return  ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<?> createAccount(@RequestBody AccountCreationRequest request) {
        try {
            User user = authService.createAcc(
                    request.getUsername(),
                    request.getPassword(),
                    request.getFullName()  // <-- Truyền tên khách hàng
            );
            return ResponseEntity.ok(user);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Lỗi server: " + e.getMessage());
        }
    }

    @PostMapping("/registerAdmin")
    public ResponseEntity<?> createAdminAccount(@RequestBody AccountCreationRequest request) {
        try {
            User user = authService.createAdminAccount(
                    request.getUsername(),
                    request.getPassword(),
                    request.getFullName()
            );
            return ResponseEntity.ok(user);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Lỗi server: " + e.getMessage());
        }
    }

}
