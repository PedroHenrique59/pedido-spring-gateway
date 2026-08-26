package com.example.order;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService service;
    private final OrderRepository repository;

    public OrderController(OrderService service, OrderRepository repository) {
        this.service = service; this.repository = repository;
    }

    @PostMapping
    public Order create(@Valid @RequestBody OrderService.CreateOrderRequest request, HttpServletRequest http) {
        return service.create(Long.valueOf((String) http.getAttribute("userId")), request);
    }

    @GetMapping
    public List<Order> list(HttpServletRequest http) {
        return repository.findByUserIdOrderByCreatedAtDesc(Long.valueOf((String) http.getAttribute("userId")));
    }

    @GetMapping("/{id}")
    public Order get(@PathVariable Long id, HttpServletRequest http) {
        Long userId = Long.valueOf((String) http.getAttribute("userId"));
        return repository.findById(id)
                .filter(o -> o.getUserId().equals(userId))
                .orElseThrow(() -> new IllegalArgumentException("Pedido não encontrado"));
    }
}
