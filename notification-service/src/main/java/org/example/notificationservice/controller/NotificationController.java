package org.example.notificationservice.controller;

import org.example.notificationservice.Entity.Notification;
import org.example.notificationservice.repository.NotificationRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationRepository notificationRepository;

    public NotificationController(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @GetMapping
    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }

    @GetMapping("/unread")
    public List<Notification> getUnreadNotifications() {
        return notificationRepository.findByReadStatusFalse();
    }
    @GetMapping("/user/{userId}")
    public List<Notification> getNotificationsByUser(@PathVariable Long userId) {
        return notificationRepository.findByRecipientId(userId);
    }
    @GetMapping("/user/{userId}/unread")
    public List<Notification> getUnreadNotificationsByUser(@PathVariable Long userId) {
        return notificationRepository.findByRecipientIdAndReadStatusFalse(userId);
    }
    @PutMapping("/{id}/read")
    public ResponseEntity<?> markAsRead(@PathVariable Long id) {
        return notificationRepository.findById(id)
                .map(notification -> {
                    notification.setReadStatus(true);
                    notificationRepository.save(notification);
                    return ResponseEntity.ok("Notification marked as read");
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
