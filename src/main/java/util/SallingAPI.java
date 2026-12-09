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
        HttpResponse<String> response;
        try {
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new IOException("Kunne ikke forbinde til Salling API. Tjek din internetforbindelse.", e);
        }

        int status = response.statusCode();
        if (status != 200) {
            throw new IOException(errorMessage(status));
        }

        return response.body();
    }

    // metode til at se hvilken form for fejl det er man modtager i fremtiden, internet/server/ikke flere tokens osv.
    private String errorMessage(int status) {
        return switch (status) {
            case 401 -> "Salling API afviste din SALLING_TOKEN (401). Tjek at nøglen er rigtig og ikke slettet på developer.sallinggroup.com.";
            case 403 -> "Din nøgle har ikke adgang til Food Waste API (403). Tjek Access Scope på din application på developer.sallinggroup.com.";
            case 429 -> "Du har brugt dagens API-kald (429). Grænsen er 100 kald om dagen per nøgle. Prøv igen i morgen.";
            default -> {
                if (status >= 500) {
                    yield "Salling API har problemer lige nu (" + status + "). Prøv igen senere.";
                }
                yield "Salling API svarede med en uventet status: " + status;
            }
        };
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

        if (token == null || token.isBlank()) {
            System.err.println("SALLING_TOKEN er ikke sat. Tilføj SALLING_TOKEN=din-nøgle under Environment variables "
                    + "i din run-konfiguration, eller kør: setx SALLING_TOKEN \"din-nøgle\" og genstart IntelliJ.");
            return stores;
        }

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
        } catch (IOException e) {
            System.err.println(e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Hentning fra Salling API blev afbrudt.");
        }

        return stores;
    }
}