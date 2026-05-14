package com.example.bookingservice.client;

import com.example.bookingservice.dto.OfferDTO;
import jakarta.ejb.Stateless;
import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Stateless
public class CatalogClient {

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final Jsonb jsonb = JsonbBuilder.create();

    public OfferDTO getOfferById(Long offerId) {
        try {
            String url = "http://localhost:8082/api/catalog/offers/" + offerId;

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

            return jsonb.fromJson(response.body(), OfferDTO.class);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}