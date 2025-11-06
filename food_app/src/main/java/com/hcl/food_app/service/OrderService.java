package com.hcl.food_app.service;

import com.hcl.food_app.entity.Order;
import java.util.List;

public interface OrderService {
    Order placeOrderForUser(String email, String address);
    Order getOrderById(Long orderId);
    List<Order> getAllOrders();
    void deleteOrder(Long orderId);
    Order updateOrder(Long orderId, Order updatedOrder);
}