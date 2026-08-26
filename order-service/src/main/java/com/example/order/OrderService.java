package com.example.order;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.Instant;

@Service
public class OrderService {
    private final OrderRepository repository;
    private final KafkaTemplate<String, OrderCreatedEvent> kafka;

    public OrderService(OrderRepository repository, KafkaTemplate<String, OrderCreatedEvent> kafka) {
        this.repository = repository; this.kafka = kafka;
    }

    @Transactional
    public Order create(Long userId, CreateOrderRequest request) {
        Order order = new Order();
        order.setUserId(userId);
        order.setCustomerName(request.customerName());
        order.setStatus("CREATED");
        order.setCreatedAt(Instant.now());

        BigDecimal total = BigDecimal.ZERO;
        for (var item : request.items()) {
            order.getItems().add(new OrderItem(item.product(), item.quantity(), item.unitPrice()));
            total = total.add(item.unitPrice().multiply(BigDecimal.valueOf(item.quantity())));
        }
        order.setTotal(total);
        Order saved = repository.save(order);

        kafka.send("order.created", saved.getId().toString(),
                new OrderCreatedEvent(saved.getId(), saved.getUserId(), saved.getTotal()));
        return saved;
    }

    public record CreateOrderRequest(String customerName, java.util.List<ItemRequest> items) {}
    public record ItemRequest(String product, int quantity, BigDecimal unitPrice) {}
    public record OrderCreatedEvent(Long orderId, Long userId, BigDecimal total) {}
}
