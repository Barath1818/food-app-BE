package com.hcl.food_app.controller;

import com.hcl.food_app.DTO.CartDTO;
import com.hcl.food_app.entity.Cart;
import com.hcl.food_app.entity.User;
import com.hcl.food_app.repository.UserRepository;
import com.hcl.food_app.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private UserRepository userRepository;

    private User getLoggedInUser(Authentication authentication) {
        String email = authentication.getName(); // email is used as username
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @PostMapping("/add")
    public Cart addItemToCart(@RequestBody CartDTO cartDTO, Authentication authentication) {
        User user = getLoggedInUser(authentication);
        return cartService.addItemToCart(user, cartDTO);
    }

    @PutMapping("/update/{cartItemId}")
    public Cart updateCartItem(@PathVariable Long cartItemId,
                               @RequestParam int quantity,
                               Authentication authentication) {
        User user = getLoggedInUser(authentication);
        return cartService.updateItemInCart(user, cartItemId, quantity);
    }

    @DeleteMapping("/delete/{cartItemId}")
    public String deleteCartItem(@PathVariable Long cartItemId, Authentication authentication) {
        User user = getLoggedInUser(authentication);
        cartService.removeItemFromCart(user, cartItemId);
        return "Item removed from cart";
    }

    @GetMapping("/view")
    public Cart viewCart(Authentication authentication) {
        User user = getLoggedInUser(authentication);
        return cartService.getCartByUser(user);
    }
}