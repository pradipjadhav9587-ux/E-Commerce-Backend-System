package com.ecommerce.service;

import com.ecommerce.entity.*;
import com.ecommerce.repository.*;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PaymentService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;

    public PaymentService(OrderRepository orderRepository,
                          UserRepository userRepository,
                          CartItemRepository cartItemRepository,
                          ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
    }

    //STEP 1: CALCULATE TOTAL 
    public double calculateTotal(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<CartItem> cartItems = cartItemRepository.findByUser(user);

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        double total = 0;

        for (CartItem item : cartItems) {
            total += item.getProduct().getPrice() * item.getQuantity();
        }

        return total;
    }

    //STEP 2: FINAL PAYMENT (CALLED AFTER STRIPE SUCCESS)
    public Order pay(Long userId) {

        // 1)Get user
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2️)Get cart items
        List<CartItem> cartItems = cartItemRepository.findByUser(user);

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        double totalAmount = 0;
        List<Product> purchasedProducts = new ArrayList<>();

        // 3️)STOCK VALIDATION + CALCULATE TOTAL
        for (CartItem item : cartItems) {

            Product product = item.getProduct();

            if (product.getQuantity() < item.getQuantity()) {
                throw new RuntimeException(
                        "Insufficient stock for product: " + product.getName()
                );
            }

            totalAmount += product.getPrice() * item.getQuantity();
        }

        // 4️)REDUCE PRODUCT STOCK
        for (CartItem item : cartItems) {

            Product product = item.getProduct();

            product.setQuantity(product.getQuantity() - item.getQuantity());

            productRepository.save(product);

            // add to order list
            purchasedProducts.add(product);
        }

        // 5️)CREATE ORDER
        Order order = new Order();
        order.setUser(user);
        order.setTotalAmount(totalAmount);
        order.setStatus("PAID");
        order.setPaymentId("PAY_" + System.currentTimeMillis());
        order.setProducts(purchasedProducts);

        Order savedOrder = orderRepository.save(order);

        // 6️)CLEAR CART
        cartItemRepository.deleteAll(cartItems);

        return savedOrder;
    }
}