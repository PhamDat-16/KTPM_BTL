package com.bookstore.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class CartItem {
    private Long bookId;
    private String title;
    private String image;
    private Double price;
    private Integer quantity;

    public Double getSubTotal() {
        return this.price * this.quantity;
    }
}