package com.bookstore.service.impl;

import com.bookstore.dto.CartItem;
import com.bookstore.entity.Order;
import com.bookstore.entity.OrderDetail;
import com.bookstore.repository.BookRepository;
import com.bookstore.repository.OrderRepository;
import com.bookstore.service.CartService;
import com.bookstore.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final BookRepository bookRepository;
    private final CartService cartService;

    @Override
    @Transactional
    public Order placeOrder(String name, String email, String phone, String address) {
        List<CartItem> cartItems = cartService.getCartItems();
        if (cartItems.isEmpty()) throw new RuntimeException("Giỏ hàng trống!");

        Order order = Order.builder()
                .customerName(name)
                .customerEmail(email)
                .customerPhone(phone)
                .shippingAddress(address)
                .orderDate(LocalDateTime.now())
                .status("PENDING")
                .totalAmount(cartService.getTotalPrice())
                .orderDetails(new ArrayList<>())
                .build();

        for (CartItem item : cartItems) {
            OrderDetail detail = OrderDetail.builder()
                    .order(order)
                    .book(bookRepository.findById(item.getBookId()).orElse(null))
                    .quantity(item.getQuantity())
                    .price(item.getPrice())
                    .build();
            order.getOrderDetails().add(detail);
        }

        Order savedOrder = orderRepository.save(order);
        cartService.clearCart();
        return savedOrder;
    }
}