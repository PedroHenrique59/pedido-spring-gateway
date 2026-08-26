package com.example.notification;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class NotificationConsumer {
    private final NotificationRepository repo;
    public NotificationConsumer(NotificationRepository repo){this.repo=repo;}

    @KafkaListener(topics="order.created")
    public void consume(OrderCreatedEvent event){
        repo.save(new Notification(event.userId(), event.orderId(),
                "Pedido #" + event.orderId() + " criado com sucesso. Total: " + event.total()));
    }

    public record OrderCreatedEvent(Long orderId, Long userId, BigDecimal total) {}
}
