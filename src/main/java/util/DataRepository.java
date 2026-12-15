package util;

import main.PriceObservation;
import main.Product;
import main.ShoppingList;

import java.util.Map;

public interface DataRepository {
    void saveProduct(Product product);
    void saveShoppingList(ShoppingList shoppingList);
    void savePriceObservation(String productEan, PriceObservation observation);

    Map<String, Product> loadProducts();
    /*ShoppingList loadShoppingList();*/

    ShoppingList loadShoppingList(Map<String, Product> products);
}
