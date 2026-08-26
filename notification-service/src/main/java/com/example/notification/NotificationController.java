package com.example.notification;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/notifications")
public class NotificationController {
    private final NotificationRepository repo;
    public NotificationController(NotificationRepository repo){this.repo=repo;}
    @GetMapping
    public List<Notification> list(@RequestParam Long userId){return repo.findByUserIdOrderByCreatedAtDesc(userId);}
}
