package com.example.bookingservice.client;

import com.example.bookingservice.dto.UserDTO;
import jakarta.ejb.Stateless;
import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;

import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Stateless
public class UserClient {

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final Jsonb jsonb = JsonbBuilder.create();

    public UserDTO getUserById(Long userId) {
        try {
            String url = "http://localhost:8081/api/users/" + userId;

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            if (response.statusCode() != 200) {
                return null;
            }

            return jsonb.fromJson(response.body(), UserDTO.class);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean deductWallet(Long userId, BigDecimal amount) {
        try {
            String url = "http://localhost:8081/api/users/" + userId + "/wallet/deduct?amount=" + amount;

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .POST(HttpRequest.BodyPublishers.noBody())
                    .build();

            HttpResponse<String> response = httpClient.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            return response.statusCode() == 200;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}