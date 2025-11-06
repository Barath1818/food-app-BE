package com.hcl.food_app.service;

import com.hcl.food_app.entity.*;
import com.hcl.food_app.repository.OrderRepository;
import com.hcl.food_app.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired private OrderRepository orderRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private CartService cartService;

    @Override
    public Order placeOrderForUser(String email, String address) {
        User user = userRepository.findByEmail(email).orElseThrow();
        Cart cart = cartService.getCartByUser(user);

        List<OrderItem> orderItems = cart.getCartItems().stream()
        		.filter(cartItem -> cartItem.getFoodItem() != null)
        		.map(cartItem -> {
            OrderItem item = new OrderItem();
            item.setQuantity(cartItem.getQuantity());
            item.setDiscount(0.0);
            item.setOrderedProductPrice(cartItem.getPrice());
            item.setProduct(cartItem.getFoodItem()); // must not be null
//            item.setPriceAtPurchase(cartItem.getFoodItem().getPrice()); // must not be null
            return item;
        }).toList();
        
        

        double totalAmount = orderItems.stream()
            .mapToDouble(OrderItem::getOrderedProductPrice)
            .sum();

        // Create Order
        Order order = new Order();
        order.setEmail(email);
        order.setUser(user);
        order.setOrderItems(orderItems);
        order.setOrderDate(LocalDate.now());
        order.setTotalAmount(totalAmount);
        order.setOrderStatus("Ordered");
        order.setAddress(address);

        // ✅ Set cart reference here
        order.setCart(cart);

        // Set order reference in each item
        orderItems.forEach(item -> item.setOrder(order));

        // Create Payment
        Payment payment = new Payment();
        payment.setPaymentMethod("UPI");
        payment.setPaymentStatus("Completed");
        payment.setPaymentDate(LocalDate.now());
        payment.setAmount(totalAmount);
        payment.setOrder(order);
        order.setPayment(payment);

        return orderRepository.save(order);
    }

    // Other methods...

    @Override
    public Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId).orElse(null);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public void deleteOrder(Long orderId) {
        orderRepository.deleteById(orderId);
    }

    @Override
    public Order updateOrder(Long orderId, Order updatedOrder) {
        Optional<Order> existingOrderOpt = orderRepository.findById(orderId);
        if (existingOrderOpt.isPresent()) {
            Order existingOrder = existingOrderOpt.get();
            existingOrder.setEmail(updatedOrder.getEmail());
            existingOrder.setOrderItems(updatedOrder.getOrderItems());
            existingOrder.setOrderDate(updatedOrder.getOrderDate());
            existingOrder.setPayment(updatedOrder.getPayment());
            existingOrder.setTotalAmount(updatedOrder.getTotalAmount());
            existingOrder.setOrderStatus(updatedOrder.getOrderStatus());
            existingOrder.setAddress(updatedOrder.getAddress());
            return orderRepository.save(existingOrder);
        }
        return null;
    }
}