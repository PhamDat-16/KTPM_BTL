package com.bookstore.service;

import com.bookstore.dto.CartItem;
import java.util.List;

public interface CartService {
    void addToCart(Long bookId, Integer quantity);
    void updateQuantity(Long bookId, Integer quantity);
    void removeFromCart(Long bookId);
    List<CartItem> getCartItems();
    void clearCart();
    Double getTotalPrice();
}