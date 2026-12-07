package util;

import main.Store;

import java.util.Map;

public class SallingAPI implements StoreSource{
    @Override
    public Map<String, Store> fetchStores(int zip) {
        return Map.of();
    }
}
