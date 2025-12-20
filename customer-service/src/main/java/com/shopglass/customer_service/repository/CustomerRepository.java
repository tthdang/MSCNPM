package com.shopglass.customer_service.repository;

import com.shopglass.customer_service.entity.Customer;
import com.shopglass.customer_service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    Optional<Customer> findByUser_UserId(int userId);
}
