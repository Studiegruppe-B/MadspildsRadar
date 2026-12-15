package main;

import java.util.HashMap;
import java.util.Map;

public class WatchList {
    private final Map<String, Product> byEan = new HashMap<>();

    public void add(Product product) {
        byEan.put(product.getEan(), product);
    }

    public void remove(Product product) {
        byEan.remove(product.getEan());
    }

    public boolean contains(String ean) {
        return byEan.containsKey(ean);
    }

    public Map<String, Product> getEntries() {
        return this.byEan;
    }
}
