package org.example.madspildsradar;

import org.json.JSONArray;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;

public class SallingClient {
    HttpClient http = HttpClient.newHttpClient();
    String token = System.getenv("SALLING_TOKEN");

    public void saveFoodWaste() {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.sallinggroup.com/v1/food-waste/?zip=3400"))
                .header("Authorization", "Bearer " + token)
                .build();

        try {
            String body = http.send(request, HttpResponse.BodyHandlers.ofString()).body();
            Files.writeString(Path.of("hillerod.json"), new JSONArray(body).toString(2));
            System.out.println("Gemt i hillerod.json");
        } catch (IOException | InterruptedException e) {
            System.out.println("Failed to save food waste");
        }
    }
}