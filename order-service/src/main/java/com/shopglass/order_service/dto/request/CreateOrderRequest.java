package com.shopglass.order_service.dto.request;


import java.util.List;


public record CreateOrderRequest(String customerName, String customerPhone, String customerEmail, String orderAddress, List<OrderItemRequest> items) {
    public record OrderItemRequest(String productId, Integer quantity) {

    }
}
