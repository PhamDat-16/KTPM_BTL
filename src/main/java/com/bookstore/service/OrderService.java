package com.bookstore.service;

import com.bookstore.entity.Order;

public interface OrderService {
    Order placeOrder(String name, String email, String phone, String address);
}