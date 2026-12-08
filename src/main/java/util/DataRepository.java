package util;

import main.Product;
import main.ShoppingList;

import java.util.Map;

public interface DataRepository {
    void saveProduct(Product product);
    void saveShoppingList(ShoppingList shoppingList);
    Map<String, Product> loadProducts();
    ShoppingList loadShoppingList();
}
