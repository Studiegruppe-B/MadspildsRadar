package util;

import main.Product;
import main.ShoppingList;

import java.util.Map;

public class DBConnector implements DataRepository {
    @Override
    public void saveProducts(Map<String, Product> productsByEan) {

    }

    @Override
    public void saveShoppingList(ShoppingList shoppingList) {

    }

    @Override
    public Map<String, Product> loadProducts() {
        return Map.of();
    }

    @Override
    public ShoppingList loadShoppingList() {
        return null;
    }
}
