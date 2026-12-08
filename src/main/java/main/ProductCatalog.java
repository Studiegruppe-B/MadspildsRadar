package main;

import util.DataRepository;

import java.util.*;

public class ProductCatalog {

    /*
    ProductCatalog stores all products by EAN, and has methods that can be used to interact with the catalog.
     */

    private final Map<String, Product> byEan = new HashMap<>();

    public Product getOrCreate(String ean, String description, String imageUrl) {
        return byEan.computeIfAbsent(ean, e -> new Product(e, description, imageUrl));
    }
    public Product getOrCreate(DataRepository dataRepository, String ean, String description, String imageUrl) {
        return byEan.computeIfAbsent(ean, (e) -> {
            Product product = new Product(e, description, imageUrl);
            dataRepository.saveProduct(product);
            return new Product(e, description, imageUrl);
        });
    }

    public void addAll(List<Product> products) {
        for (Product p : products) {
            byEan.putIfAbsent(p.getEan(), p);
        }
    }

    public void addAll(Map<String, Product> productsByEan) {
        for (Map.Entry<String, Product> p : productsByEan.entrySet()) {
            byEan.putIfAbsent(p.getKey(), p.getValue());
        }
    }

    public Product getByEan(String ean) {
        return byEan.get(ean);
    }

    public Map<String, Product> asMap() {
        return byEan;
    }

    public Collection<Product> all() {
        return Collections.unmodifiableCollection(byEan.values());
    }
}
