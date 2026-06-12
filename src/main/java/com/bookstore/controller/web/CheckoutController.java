package com.bookstore.controller.web;

import com.bookstore.entity.Order;
import com.bookstore.service.CartService;
import com.bookstore.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class CheckoutController {

    private final CartService cartService;
    private final OrderService orderService;

    @GetMapping("/checkout")
    public String checkoutPage(Model model) {
        if (cartService.getCartItems().isEmpty()) {
            return "redirect:/cart";
        }
        model.addAttribute("totalPrice", cartService.getTotalPrice());
        return "web/checkout";
    }

    @PostMapping("/checkout/process")
    public String processCheckout(@RequestParam String name, @RequestParam String email,
                                  @RequestParam String phone, @RequestParam String address) {
        Order order = orderService.placeOrder(name, email, phone, address);
        return "redirect:/order/success/" + order.getId();
    }

    @GetMapping("/order/success/{id}")
    public String orderSuccess(@PathVariable Long id, Model model) {
        model.addAttribute("orderId", id);
        return "web/order-success";
    }
}