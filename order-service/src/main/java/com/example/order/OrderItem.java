package com.example.order;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
public class OrderItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String product;
    private int quantity;
    private BigDecimal unitPrice;

    public OrderItem() {}
    public OrderItem(String product, int quantity, BigDecimal unitPrice) {
        this.product = product; this.quantity = quantity; this.unitPrice = unitPrice;
    }
    public Long getId() { return id; }
    public String getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public BigDecimal getUnitPrice() { return unitPrice; }
}
