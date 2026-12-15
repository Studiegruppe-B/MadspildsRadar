package util;

import main.PriceObservation;
import main.Product;
import main.ShoppingList;
import main.WatchList;

import java.util.Map;

public interface DataRepository {
    void saveProduct(Product product);
    void saveShoppingList(ShoppingList shoppingList);
    void savePriceObservation(String productEan, PriceObservation observation);
    void saveWatchList(WatchList watchList);

    Map<String, Product> loadProducts();
    ShoppingList loadShoppingList(Map<String, Product> products);
    WatchList loadWatchList(Map<String, Product> products);
}
