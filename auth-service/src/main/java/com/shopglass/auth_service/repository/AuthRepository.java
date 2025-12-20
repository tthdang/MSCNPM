package com.shopglass.auth_service.repository;

import com.shopglass.auth_service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthRepository extends JpaRepository<User, Integer> {
    User findByUsername(String Username);
    boolean existsByUsername(String username);

}
