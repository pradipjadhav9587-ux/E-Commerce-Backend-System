package com.ecommerce.controller;

import com.ecommerce.dto.CartRequest;
import com.ecommerce.entity.CartItem;
import com.ecommerce.entity.User;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.service.CartService;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;
    private final UserRepository userRepository;

    public CartController(CartService cartService, UserRepository userRepository) {
        this.cartService = cartService;
        this.userRepository = userRepository;
    }

    //ADD TO CART
    @PostMapping("/add")
    public CartItem addToCart(@RequestBody CartRequest request, Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return cartService.addToCart(
                user.getId(),
                request.getProductId(),
                request.getQuantity()
        );
    }

    //GET CART
    @GetMapping
    public List<CartItem> getUserCart(Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return cartService.getUserCart(user.getId());
    }

    //REMOVE SINGLE PRODUCT
    @DeleteMapping("/remove/{productId}")
    public String removeFromCart(@PathVariable Long productId, Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return cartService.removeFromCart(user.getId(), productId);
    }

    //CLEAR FULL CART
    @DeleteMapping("/clear")
    public String clearCart(Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return cartService.clearCart(user.getId());
    }
}