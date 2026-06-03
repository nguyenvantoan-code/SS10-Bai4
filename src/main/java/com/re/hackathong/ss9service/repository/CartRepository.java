package com.re.hackathong.ss9service.repository;

import com.re.hackathong.ss9service.entity.CartItem;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CartRepository {

    private final List<CartItem> cartItems = new ArrayList<>();

    public List<CartItem> findAll() {
        return cartItems;
    }

    public Optional<CartItem> findByUserIdAndProductId(
            String userId,
            String productId
    ) {
        return cartItems.stream()
                .filter(item ->
                        item.getUserId().equals(userId)
                                && item.getProductId().equals(productId))
                .findFirst();
    }

    public List<CartItem> findByUserId(String userId) {
        return cartItems.stream()
                .filter(item -> item.getUserId().equals(userId))
                .toList();
    }

    public CartItem save(CartItem item) {

        cartItems.removeIf(i ->
                i.getId().equals(item.getId()));

        cartItems.add(item);

        return item;
    }
}