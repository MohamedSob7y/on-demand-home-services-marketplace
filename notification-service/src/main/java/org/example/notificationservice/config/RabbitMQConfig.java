package org.example.notificationservice.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String BOOKING_NOTIFICATIONS_QUEUE = "booking_notifications_queue";

    @Bean
    public Queue bookingNotificationsQueue() {
        return new Queue(BOOKING_NOTIFICATIONS_QUEUE, true);
    }
}
