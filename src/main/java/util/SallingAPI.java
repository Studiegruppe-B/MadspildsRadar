package util;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class SallingAPI implements StoreSource {

    private static final String API_URL = "https://api.sallinggroup.com/v1/food-waste/?zip=";
    private final String token = System.getenv("SALLING_TOKEN");
    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    private String fetch(String url) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder(URI.create(url))
                .header("Authorization", "Bearer " + token)
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("Request failed with status " + response.statusCode() + ": " + url);
        }

        return response.body();
    }

    private ClearanceData toClearanceData(JsonNode clearance) {
        JsonNode offer = clearance.path("offer");
        JsonNode product = clearance.path("product");

        return new ClearanceData(offer.path("ean").asText(), product.path("ean").asText(),
                product.path("description").asText(),
                offer.path("newPrice").asDouble(),
                offer.path("originalPrice").asDouble(),
                offer.path("stock").asInt(),
                offer.path("endTime").asText(),
                product.path("image").asText()
        );
    }

    @Override
    public List<StoreData> fetchStores(int zip) {
        List<StoreData> stores = new ArrayList<>();

        try {
            String jsonBody = fetch(API_URL + zip);

            JsonNode root = mapper.readTree(jsonBody);
            for (JsonNode entry : root) {
                JsonNode store = entry.path("store");
                JsonNode address = store.path("address");   // adressen ligger inde i store

                List<ClearanceData> clearances = new ArrayList<>();
                for (JsonNode clearance : entry.path("clearances")) {
                    clearances.add(toClearanceData(clearance));
                }

                stores.add(new StoreData(
                        store.path("id").asText(),
                        store.path("name").asText(),
                        address.path("city").asText(),
                        address.path("street").asText(),
                        address.path("zip").asInt(),
                        clearances
                ));
            }
        } catch (IOException | InterruptedException e) {
            System.out.println(e);
        }

        return stores;
    }
}