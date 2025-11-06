package com.hcl.food_app.service;

import com.hcl.food_app.DTO.CartDTO;
import com.hcl.food_app.entity.*;
import com.hcl.food_app.repository.*;
import com.hcl.food_app.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;

@Service
public class CartServiceImpl implements CartService {

    @Autowired private CartRepository cartRepository;
    @Autowired private FoodItemRepository foodItemRepository;
    @Autowired private CartItemRepository cartItemRepository;

    @Override
    public Cart addItemToCart(User user, CartDTO cartDTO) {
        Cart cart = cartRepository.findByUser(user).orElseGet(() -> {
            Cart newCart = new Cart(null, user, new HashSet<>());
            return cartRepository.save(newCart);
        });

        FoodItem foodItem = foodItemRepository.findById(cartDTO.getFoodItemId())
                .orElseThrow(() -> new RuntimeException("Food item not found"));

        int requestedQuantity = cartDTO.getQuantity();
        if (foodItem.getQuantity() < requestedQuantity) {
            throw new RuntimeException("Not enough stock available");
        }

        // Reduce stock
        foodItem.setQuantity(foodItem.getQuantity() - requestedQuantity);
        foodItemRepository.save(foodItem);

        CartItem cartItem = new CartItem(null, cart, foodItem, requestedQuantity, foodItem.getPrice() * requestedQuantity);
        cart.getCartItems().add(cartItem);
        cartItemRepository.save(cartItem);

        return cartRepository.save(cart);
    }

    @Override
    public Cart updateItemInCart(User user, Long cartItemId, int newQuantity) {
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        if (!cartItem.getCart().getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Unauthorized access");
        }

        FoodItem foodItem = cartItem.getFoodItem();
        int currentQuantity = cartItem.getQuantity();
        int quantityDifference = newQuantity - currentQuantity;

        if (quantityDifference > 0 && foodItem.getQuantity() < quantityDifference) {
            throw new RuntimeException("Not enough stock available to increase quantity");
        }

        // Adjust stock
        foodItem.setQuantity(foodItem.getQuantity() - quantityDifference);
        foodItemRepository.save(foodItem);

        cartItem.setQuantity(newQuantity);
        cartItem.setPrice(foodItem.getPrice() * newQuantity);
        cartItemRepository.save(cartItem);

        return cartItem.getCart();
    }

    @Override
    public void removeItemFromCart(User user, Long cartItemId) {
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        if (!cartItem.getCart().getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Unauthorized access");
        }

        // Restore stock
        FoodItem foodItem = cartItem.getFoodItem();
        foodItem.setQuantity(foodItem.getQuantity() + cartItem.getQuantity());
        foodItemRepository.save(foodItem);

        cartItemRepository.delete(cartItem);
    }


    @Override
    public Cart getCartByUser(User user) {
        return cartRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart not found for user"));
    }
}