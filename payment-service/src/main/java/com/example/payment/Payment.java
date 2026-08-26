package com.example.payment;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity
public class Payment {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) Long id;
    Long orderId;
    BigDecimal amount;
    String status;
    public Payment() {}
    public Payment(Long orderId, BigDecimal amount, String status){this.orderId=orderId;this.amount=amount;this.status=status;}
    public Long getId(){return id;} public Long getOrderId(){return orderId;} public BigDecimal getAmount(){return amount;} public String getStatus(){return status;}
}
