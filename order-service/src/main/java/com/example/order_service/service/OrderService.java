package com.example.order_service.service;

import com.example.order_service.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrderService {
    Page<Order> getAllOrders(Pageable pageable);
    Order getOrderById(Long Id);
    Order createOrder(Order order);
}
