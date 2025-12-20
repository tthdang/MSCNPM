package com.shopglass.customer_service.dto.request;

public record CustomerRequest(
        int userId,
        String customerName,
        String customerEmail,
        String customerPhone,
        String customerAddress
) {
}
