package com.example.notification;
import jakarta.persistence.*;
import java.time.Instant;
@Entity
public class Notification {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) Long id;
    Long userId;
    Long orderId;
    String message;
    Instant createdAt;
    public Notification(){}
    public Notification(Long userId,Long orderId,String message){this.userId=userId;this.orderId=orderId;this.message=message;this.createdAt=Instant.now();}
    public Long getId(){return id;} public Long getUserId(){return userId;} public Long getOrderId(){return orderId;} public String getMessage(){return message;} public Instant getCreatedAt(){return createdAt;}
}
