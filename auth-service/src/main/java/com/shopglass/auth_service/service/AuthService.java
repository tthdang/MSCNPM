package com.shopglass.auth_service.service;

import com.shopglass.auth_service.dto.response.ChangePasswordResponse;
import com.shopglass.auth_service.dto.response.LoginResponse;
import com.shopglass.auth_service.entity.Role;
import com.shopglass.auth_service.entity.User;
import com.shopglass.auth_service.repository.AuthRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private AuthRepository authRepository;

    //Đăng nhập
    public LoginResponse login(String username, String password) {
        User user = authRepository.findByUsername(username);
        if (user==null) {
            LoginResponse response = new LoginResponse();
            response.setMessage("No exist account");
            return response;
        }

        if (!password.equals(user.getPassword())) {
            LoginResponse response = new LoginResponse();
            response.setMessage("Password incorrect");
            return response;
        }

        LoginResponse response = new LoginResponse();
        response.setMessage("Login successful");
        response.setRole(user.getRole());

        return response;
    }

    //register
    @Transactional
    public User createAcc(String username, String password, String fullName) {
        if (authRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Username đã tồn tại!");
        }
        User user = User.builder()
                .username(username)
                .password(password)
                .fullName(fullName)  // Lưu tên khách hàng
                .role(Role.User)
                .build();
        return authRepository.save(user);
    }

    @Transactional
    public User createAdminAccount(String username, String password, String fullName) {
        if (authRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Username đã tồn tại!");
        }
        User user = User.builder()
                .username(username)
                .password(password)
                .fullName(fullName)
                .role(Role.Admin)
                .build();
        return authRepository.save(user);
    }

    public User getAccount(int id){
        return authRepository.findById(id).orElseThrow(() -> new RuntimeException("Account not found"));
    }


}
