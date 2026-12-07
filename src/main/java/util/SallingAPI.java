package util;

import main.Store;
import org.json.JSONArray;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class SallingAPI implements StoreSource{
    HttpClient http = HttpClient.newHttpClient();
    String token = System.getenv("SALLING_TOKEN");

    @Override
    public Map<String, Store> fetchStores(int zip) {
        return Map.of();
    }

    public void saveFoodWaste(int zip) {
        try {
            String body = fetchFoodWaste(zip);
            Files.writeString(Path.of("foodwaste_" + zip + ".json"), new JSONArray(body).toString(2));
            System.out.println("Gemt i foodwaste_" + zip + ".json");
        } catch (IOException | InterruptedException e) {
            System.out.println("Failed to save food waste");
        }
    }

    private String fetchFoodWaste(int zip) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.sallinggroup.com/v1/food-waste/?zip=" + zip))
                .header("Authorization", "Bearer " + token)
                .build();

        return http.send(request, HttpResponse.BodyHandlers.ofString()).body();
    }
}
