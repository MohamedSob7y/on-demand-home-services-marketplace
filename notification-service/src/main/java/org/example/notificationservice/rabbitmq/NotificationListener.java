package org.example.notificationservice.rabbitmq;

import org.example.notificationservice.Entity.Notification;
import org.example.notificationservice.repository.NotificationRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationListener {

    private final NotificationRepository notificationRepository;

    public NotificationListener(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @RabbitListener(queues = "booking_notifications_queue")
    public void receiveNotification(String message) {
        Notification notification = new Notification(message);
        notificationRepository.save(notification);

        System.out.println("Notification received and saved: " + message);
    }
}
