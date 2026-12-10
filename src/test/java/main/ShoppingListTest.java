package main;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShoppingListTest {
    WasteRadar wasteRadar;
    Product p;

    @BeforeEach
    void beforeEach() {
        wasteRadar = new WasteRadar();
        wasteRadar.load();

        p = new Product("TEST", "TEST", "TEST");
    }

    @Test
    void getEntries() {
        wasteRadar.getUser().getShoppingList().add(new ShoppingListEntry(p));
        wasteRadar.getUser().getShoppingList().add(new ShoppingListEntry(p));

        System.out.println(wasteRadar.getUser().getShoppingList().getEntries().size());

        System.out.println(wasteRadar.getUser().getShoppingList().count("TEST"));
    }
}