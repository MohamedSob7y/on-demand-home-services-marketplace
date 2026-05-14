package org.example.notificationservice.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 1000)
    private String message;

    private LocalDateTime createdAt;
    private Long recipientId;
    private String recipientRole;
    private boolean readStatus = false;

    public Notification() {
    }

    public Notification(String message) {
        this.message = message;
        this.createdAt = LocalDateTime.now();
        this.readStatus = false;
    }

    public Long getId() {
        return id;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public boolean isReadStatus() {
        return readStatus;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setReadStatus(boolean readStatus) {
        this.readStatus = readStatus;
    }
}