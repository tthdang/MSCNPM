package com.shopglass.customer_service.dto.response;

public record CustomerResponse(
        Integer CustomerId,
        int userId,
        String username,
        String CustomerName,
        String CustomerEmail,
        String CustomerPhone,
        String CustomerAddress
) {

}
