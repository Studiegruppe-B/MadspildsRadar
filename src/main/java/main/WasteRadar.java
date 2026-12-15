package main;

import util.*;

import java.time.Instant;
import java.util.*;

public class WasteRadar  {
    private final User user = new User(3400);
    private final StoreSource storeSource = new FakeSource();
    private final DataRepository dataRepository = new SQLRepository();
    private final ProductCatalog productCatalog = new ProductCatalog();

    public static Map<String, Store> stores = new HashMap<>();
    private final Set<String> onOfferEans = new HashSet<>();


    public void load() {
        // Order is very important! Otherwise, offers don't get a product reference
        loadProducts();
        loadStores();

        Map<String, Product> products = productCatalog.asMap();
        ShoppingList shoppingList = dataRepository.loadShoppingList(products);
        user.setShoppingList(shoppingList);

        WatchList watchList = dataRepository.loadWatchList(products);
        user.setWatchList(watchList);
    }

    private void loadProducts() {
        productCatalog.addAll(dataRepository.loadProducts());
    }

    private void loadStores() {
        List<StoreData> storeData = storeSource.fetchStores(user.getZip()); // Get store data from source.

        for (StoreData sData : storeData) { // Iterate through each set of StoreData
            Store store = new Store(sData.name(), sData.id(), sData.city(), sData.street(), sData.zip());
            stores.put(store.getId(), store);

            for (ClearanceData oData : sData.offers()) { // Create an offer, and attach a product if absent (else create a new product).
                Product product = productCatalog.getOrCreate(dataRepository, oData.productEan(), oData.description(), oData.imageUrl());
                Offer offer = new Offer(oData.offerEan(), oData.price(), oData.originalPrice(), oData.stock(), oData.endTime(), product, store);

                store.addOffer(offer);
                onOfferEans.add(product.getEan());
                recordPrice(product, offer, Instant.now().toString());
            }
        }
    }



    private void recordPrice(Product product, Offer offer, String observedAt) {
        PriceObservation observation = new PriceObservation(offer.getPrice(), observedAt, offer.getStore().getId(), offer.getStore().getName());
        if (product.getPriceHistory().recordIfChanged(observation)) {
            dataRepository.savePriceObservation(product.getEan(), observation);
        }
    }

    public boolean isOnOffer(Product product) {
        return onOfferEans.contains(product.getEan());
    }

    public User getUser() {
        return user;
    }

    public DataRepository getDataRepository() {
        return dataRepository;
    }

    public ProductCatalog getProductCatalog() {
        return productCatalog;
    }

    public Map<String, Store> getStores() {
        return stores;
    }
}
