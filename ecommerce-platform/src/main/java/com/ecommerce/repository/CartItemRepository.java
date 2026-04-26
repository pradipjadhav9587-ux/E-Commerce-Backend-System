package com.ecommerce.repository;

import com.ecommerce.entity.CartItem;
import com.ecommerce.entity.User;
import com.ecommerce.entity.Product;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    //Get all cart items for user
    List<CartItem> findByUser(User user);

    //Find cart item by user + product
    Optional<CartItem> findByUserAndProduct(User user, Product product);
}