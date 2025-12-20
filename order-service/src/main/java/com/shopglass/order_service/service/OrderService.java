package com.shopglass.order_service.service;

import com.shopglass.order_service.dto.request.CreateOrderRequest;
import com.shopglass.order_service.entity.Order;
import com.shopglass.order_service.entity.OrderItem;
import com.shopglass.order_service.repository.OrderRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class OrderService {
    private final OrderRepository orderRepository;
    private final RestTemplate restTemplate;
    @Value("${app.product-service-url:http://product-service:8080}")
    private String productUrl;

    public OrderService(OrderRepository orderRepository, RestTemplate restTemplate) {
        this.orderRepository = orderRepository;
        this.restTemplate = restTemplate;
    }


    @Transactional
    public Order create(CreateOrderRequest request) {
        Order order = new Order();
        order.setCustomerName(request.customerName());
        order.setCustomerPhone(request.customerPhone());
        order.setCustomerEmail(request.customerEmail());
        order.setOrderAddress(request.orderAddress());

        //Biến để tính tiền tổng Order
        BigDecimal totalAmount = BigDecimal.ZERO;
        for (CreateOrderRequest.OrderItemRequest i : request.items()) {
            Map<String, Object> p = restTemplate.getForObject(productUrl + "/api/products/" + i.productId(), Map.class);

            //Báo lỗi khi không timf thây sản phẩm
            if (p == null) {
                throw new RuntimeException("Không tìm thấy sản phẩm có ID: " + i.productId());
            }
            String name = (String) p.get("productName");
            Double price = Double.valueOf(p.get("productPrice").toString());
            Integer stock = (Integer) p.get("productStock");

            // Báo lỗi khi không dủ sản phẩm
            if (stock < i.quantity()) {
                throw new RuntimeException("Sản phẩm " + name + " chỉ còn " + stock + " cái!");
            }

            //Trừ sản phẩm trong kho khi đặt hàng
            p.put("productStock", stock - i.quantity());
            restTemplate.put(productUrl + "/api/products/" + i.productId(), p);

            //Tính tổng tiền
            totalAmount = totalAmount.add(BigDecimal.valueOf(price * i.quantity()));
            order.addItem(new OrderItem(i.productId(), name, price, i.quantity()));
        }

        return orderRepository.save(order);
    }

    public Order get(String id) {
        return orderRepository.findById(id).orElseThrow();
    }

    public List<Order> getAll(){
        return orderRepository.findAll();
    }
}
