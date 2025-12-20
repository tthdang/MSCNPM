package com.shopglass.customer_service.repository;

import com.shopglass.customer_service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
}
