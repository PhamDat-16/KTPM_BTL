package com.bookstore.service.impl;

import com.bookstore.dto.CartItem;
import com.bookstore.entity.Book;
import com.bookstore.repository.BookRepository;
import com.bookstore.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.ArrayList;
import java.util.List;

@Service
@SessionScope
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final BookRepository bookRepository;
    private final List<CartItem> cart = new ArrayList<>();

    @Override
    public void addToCart(Long bookId, Integer quantity) {
        for (CartItem item : cart) {
            if (item.getBookId().equals(bookId)) {
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }
        Book book = bookRepository.findById(bookId).orElseThrow();
        cart.add(new CartItem(book.getId(), book.getTitle(), book.getImage(), book.getPrice(), quantity));
    }

    @Override
    public void updateQuantity(Long bookId, Integer quantity) {
        if (quantity <= 0) {
            removeFromCart(bookId);
            return;
        }
        cart.stream()
            .filter(item -> item.getBookId().equals(bookId))
            .findFirst()
            .ifPresent(item -> item.setQuantity(quantity));
    }

    @Override
    public void removeFromCart(Long bookId) {
        cart.removeIf(item -> item.getBookId().equals(bookId));
    }

    @Override
    public List<CartItem> getCartItems() {
        return cart;
    }

    @Override
    public void clearCart() {
        cart.clear();
    }

    @Override
    public Double getTotalPrice() {
        return cart.stream().mapToDouble(CartItem::getSubTotal).sum();
    }
}