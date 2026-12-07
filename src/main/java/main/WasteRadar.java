package main;

import util.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WasteRadar  {
    private final User user = new User(3450);
    private final StoreSource storeSource = new FakeSource();
    private final DataRepository dataRepository = new ProductRepository();

    private Map<String, Store> stores = new HashMap<>();
    private Map<String, Product> productsByEAN = new HashMap<>();

    public void loadProducts() {
        productsByEAN = dataRepository.loadProducts();
    }

    public void loadStores() {
        List<StoreData> storeData = storeSource.fetchStores(user.getZip()); // Get store data from source.

        for (StoreData sData : storeData) { // Iterate through each set of StoreData
            String storeId = sData.id();
            Store store = new Store(storeId, sData.name(), sData.city(), sData.street(), sData.zip());
            stores.put(storeId, store);

            for (ClearanceData oData : sData.offers()) { // Create an offer, and attach a product if absent (else create a new product).
                store.addOffer(new Offer(oData.ean(), oData.price(), oData.date(), getOrCreateProduct(oData.ean(), oData.description(), oData.imageUrl()), store));
            }
        }
    }

    public Product getOrCreateProduct(String ean, String description, String imageUrl) {
        return productsByEAN.computeIfAbsent(ean, e -> new Product(e, description, imageUrl));
    }

    public User getUser() {
        return user;
    }

    public DataRepository getDataRepository() {
        return dataRepository;
    }

    public Map<String, Store> getStores() {
        return stores;
    }

    public Map<String, Product> getProductsByEAN() {
        return productsByEAN;
    }
}
