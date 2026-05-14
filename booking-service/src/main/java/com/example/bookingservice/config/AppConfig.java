package com.example.bookingservice.config;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;

@Singleton
@Startup
public class AppConfig {

    private String userServiceUrl;
    private String catalogServiceUrl;
    private String rabbitMqHost;

    @PostConstruct
    public void init() {
        userServiceUrl = "http://localhost:8081/api/users";
        catalogServiceUrl = "http://localhost:8082/api/catalog";
        rabbitMqHost = "localhost";

        System.out.println("Booking Service Config Loaded");
    }

    public String getUserServiceUrl() {
        return userServiceUrl;
    }

    public String getCatalogServiceUrl() {
        return catalogServiceUrl;
    }

    public String getRabbitMqHost() {
        return rabbitMqHost;
    }
}