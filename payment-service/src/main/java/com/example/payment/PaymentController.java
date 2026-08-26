package com.example.payment;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
@RestController
@RequestMapping("/payments")
public class PaymentController {
    private final PaymentRepository repo;
    public PaymentController(PaymentRepository repo){this.repo=repo;}

    @PostMapping("/{orderId}")
    public Payment pay(@PathVariable Long orderId, @RequestBody PaymentRequest request){
        Payment payment = new Payment(orderId, request.amount(), "APPROVED");
        return repo.save(payment);
    }

    @GetMapping("/{orderId}")
    public Payment get(@PathVariable Long orderId){
        return repo.findByOrderId(orderId).orElseThrow();
    }

    record PaymentRequest(BigDecimal amount){}
}
