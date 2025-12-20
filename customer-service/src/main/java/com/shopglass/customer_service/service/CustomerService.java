package com.shopglass.customer_service.service;

import com.shopglass.customer_service.dto.request.CustomerRequest;
import com.shopglass.customer_service.dto.response.CustomerResponse;
import com.shopglass.customer_service.entity.Customer;
import com.shopglass.customer_service.entity.User;
import com.shopglass.customer_service.repository.CustomerRepository;
import com.shopglass.customer_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;

    public CustomerResponse getOrCreateProfile(int userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Customer customer = customerRepository.findByUser_UserId(userId)
                .orElseGet(() -> {
                    Customer newCustomer = Customer.builder()
                            .user(user)
                            .customerName(user.getFullName() != null ? user.getFullName() : "")
                            .customerEmail("")
                            .customerPhone("")
                            .customerAddress("")
                            .build();
                    return customerRepository.save(newCustomer);
                });

        return new CustomerResponse(
                customer.getCustomerID(),
                user.getUserId(),
                user.getUsername(),
                customer.getCustomerName(),
                customer.getCustomerEmail(),
                customer.getCustomerPhone(),
                customer.getCustomerAddress()
        );
    }


    public CustomerResponse updateProfile(CustomerRequest request) {
        User user = userRepository.findById(request.userId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + request.userId()));

        // TÌM BẰNG userId (chính xác)
        Customer customer = customerRepository.findByUser_UserId(request.userId())
                .orElseGet(() -> {
                    // Nếu chưa có → TẠO MỚI RỖNG
                    return Customer.builder()
                            .user(user)
                            .customerName("")
                            .customerEmail("")
                            .customerPhone("")
                            .customerAddress("")
                            .build();
                });

        // Cập nhật thông tin (ghi đè nếu request có giá trị)
        customer.setCustomerName(request.customerName());
        customer.setCustomerEmail(request.customerEmail());
        customer.setCustomerPhone(request.customerPhone());
        customer.setCustomerAddress(request.customerAddress());

        customer = customerRepository.save(customer);

        return new CustomerResponse(
                customer.getCustomerID(),
                user.getUserId(),
                user.getUsername(),
                customer.getCustomerName(),
                customer.getCustomerEmail(),
                customer.getCustomerPhone(),
                customer.getCustomerAddress()
        );
    }
}
