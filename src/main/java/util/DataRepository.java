package util;

import main.Product;
import main.ShoppingList;

import java.util.Map;

public interface DataRepository {
    void saveProducts(Map<String, Product> productsByEan);
    void saveShoppingList(ShoppingList shoppingList);
    Map<String, Product> loadProducts();
    ShoppingList loadShoppingList();
}
