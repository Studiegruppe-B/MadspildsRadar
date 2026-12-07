package main;

import util.DataRepository;
import util.ProductRepository;
import util.SallingAPI;

import java.util.HashMap;
import java.util.Map;

public class WasteRadar  {
    private final User user = new User(3450);
    private final SallingAPI sallingAPI = new SallingAPI();
    private final DataRepository dataRepository = new ProductRepository();

    private Map<String, Store> stores = new HashMap<>();
    private Map<String, Product> productsByEAN = new HashMap<>();

    public void loadProducts() {
        productsByEAN = dataRepository.loadProducts();
    }

    public User getUser() {
        return user;
    }

    public SallingAPI getSallingAPI() {
        return sallingAPI;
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
