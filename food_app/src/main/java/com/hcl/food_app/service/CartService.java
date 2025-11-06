package com.hcl.food_app.service;

import com.hcl.food_app.DTO.CartDTO;
import com.hcl.food_app.entity.Cart;
import com.hcl.food_app.entity.User;

public interface CartService {
    Cart addItemToCart(User user, CartDTO cartDTO);
    Cart updateItemInCart(User user, Long cartItemId, int quantity);
    void removeItemFromCart(User user, Long cartItemId);
    Cart getCartByUser(User user);
}